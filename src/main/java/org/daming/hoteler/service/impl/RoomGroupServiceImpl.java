package org.daming.hoteler.service.impl;

import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.base.logger.LoggerManager;
import org.daming.hoteler.constants.ErrorCodeConstants;
import org.daming.hoteler.constants.RoomGroupErrorCodeConstants;
import org.daming.hoteler.pojo.Pageable;
import org.daming.hoteler.pojo.RoomGroup;
import org.daming.hoteler.pojo.RoomGroupDashboardRow;
import org.daming.hoteler.pojo.RoomGroupWithCountRow;
import org.daming.hoteler.pojo.enums.RoomGroupType;
import org.daming.hoteler.pojo.request.AssignRoomGroupRequest;
import org.daming.hoteler.pojo.request.CreateRoomGroupRequest;
import org.daming.hoteler.pojo.request.UpdateRoomGroupRequest;
import org.daming.hoteler.repository.jdbc.IRoomDao;
import org.daming.hoteler.repository.jdbc.IRoomGroupDao;
import org.daming.hoteler.service.IErrorService;
import org.daming.hoteler.service.IRoomGroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class RoomGroupServiceImpl implements IRoomGroupService {

    private final IRoomGroupDao roomGroupDao;
    private final IRoomDao roomDao;

    private IErrorService errorService;

    @Autowired
    public void setErrorService(IErrorService errorService) {
        this.errorService = errorService;
    }

    @Override
    public RoomGroup create(CreateRoomGroupRequest request, String operator) throws HotelerException {
        if (request.getType() == null) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "type is required");
        }
        if (request.getCode() == null || request.getCode().isBlank()) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "code is required");
        }
        if (request.getName() == null || request.getName().isBlank()) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "name is required");
        }
        var type = this.toRoomGroupType(request.getType());

        // (type, code) 业务唯一性校验：软删除后允许复用相同编码
        if (this.roomGroupDao.existsByTypeAndCode(type, request.getCode())) {
            throw this.duplicateCodeException(request.getCode());
        }
        try {
            var group = new RoomGroup();
            group.setType(type);
            group.setCode(request.getCode());
            group.setName(request.getName());
            if (Objects.nonNull(request.getSortOrder())) {
                group.setSortOrder(request.getSortOrder());
            }
            var groupId = this.roomGroupDao.create(group, operator);
            group.setId(groupId);
            return group;
        } catch (Exception ex) {
            // 并发的创建请求可能同时通过前置校验，最终由唯一索引兜底
            if (this.isDuplicateKey(ex)) {
                throw this.duplicateCodeException(request.getCode());
            }
            LoggerManager.getCommonLogger().error("fail to create room group", ex);
            throw this.errorService.createHotelerException(RoomGroupErrorCodeConstants.CREATE_ROOM_GROUP_ERROR_CODE, ex);
        }

    }

    @Override
    public RoomGroup update(String groupId, UpdateRoomGroupRequest request, String operator) throws HotelerException {
        var group = this.roomGroupDao.get(groupId)
                .orElseThrow(() -> this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE));
        if (request.getName() != null) {
            if (request.getName().isBlank()) {
                throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "name must not be blank");
            }
            group.setName(request.getName());
        }
        if (request.getSortOrder() != null) {
            group.setSortOrder(request.getSortOrder());
        }
        if (request.getActive() != null) {
            group.setActive(request.getActive());
        }

        int affected = roomGroupDao.update(group, operator);
        if (affected == 0) {
            // 并发下可能被软删除，兜底
            LoggerManager.getCommonLogger().error( "room group not found or deleted: " + groupId);
            throw this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE);
        }
        return group;
    }

    @Override
    @Transactional
    public void delete(String groupId, String operator) throws HotelerException {
        this.roomGroupDao.get(groupId)
                .orElseThrow(() -> this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE));
        try {
            // 软删除分组前，先解除其下房间的分组关联（房间本身保留）
            this.roomDao.clearGroupByGroupId(groupId, operator);
            int affected = this.roomGroupDao.delete(groupId, operator);
            if (affected == 0) {
                // 并发下可能已被软删除，兜底
                LoggerManager.getCommonLogger().error("room group not found or deleted: " + groupId);
                throw this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE);
            }
        } catch (HotelerException ex) {
            throw ex;
        } catch (Exception ex) {
            LoggerManager.getCommonLogger().error("fail to delete room group", ex);
            throw this.errorService.createHotelerException(RoomGroupErrorCodeConstants.DELETE_ROOM_GROUP_ERROR_CODE, ex);
        }
    }

    @Override
    public RoomGroup get(String groupId) throws HotelerException {
        var group = this.roomGroupDao.get(groupId).orElseThrow(() -> this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE));
        return group;
    }

    @Override
    public List<RoomGroupWithCountRow> list(RoomGroupType type, Boolean active) {
        return this.roomGroupDao.listWithRoomCount(type, active);
    }

    @Override
    public List<RoomGroupWithCountRow> list(RoomGroupType type, Boolean active, Pageable pageable) {
        return this.roomGroupDao.listWithRoomCount(type, active, pageable);
    }

    @Override
    public int count(RoomGroupType type, Boolean active) {
        return this.roomGroupDao.countWithRoomCount(type, active);
    }

    @Override
    @Transactional
    @CacheEvict(cacheNames = {"room", "rooms", "roomList"}, allEntries = true)
    public String assignRoom(Long roomId, AssignRoomGroupRequest request, String operator) {
        Assert.notNull(roomId, "roomId should not be null");
        Assert.notNull(request, "request should not be null");

        var groupId = request.getGroupId();
        if (Objects.nonNull(groupId)) {
            groupId = groupId.trim();
            if (groupId.isEmpty()) {
                throw this.badRequest("groupId must not be blank");
            }
            this.validateGroupId(groupId);
        }

        var room = this.roomDao.get(roomId);
        if (Objects.isNull(room)) {
            throw this.badRequest("room not found: " + roomId);
        }

        if (Objects.nonNull(groupId)) {
            var group = this.roomGroupDao.get(groupId)
                    .orElseThrow(() -> this.errorService.createHotelerException(
                            RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE));
            if (!group.isActive()) {
                throw this.badRequest("room group is not active: " + groupId);
            }
        }

        try {
            int affected = this.roomDao.assignGroup(roomId, groupId, operator);
            if (affected == 0) {
                // 并发下房间可能已被删除
                throw this.badRequest("room not found: " + roomId);
            }
            return groupId;
        } catch (HotelerException ex) {
            throw ex;
        } catch (Exception ex) {
            LoggerManager.getCommonLogger().error("fail to assign room to room group", ex);
            throw this.errorService.createHotelerException(
                    RoomGroupErrorCodeConstants.ASSIGN_ROOM_GROUP_ERROR_CODE, ex);
        }
    }

    @Override
    public List<RoomGroupDashboardRow> dashboard(RoomGroupType type, Boolean active) {
        return roomGroupDao.dashboard(type, active);

    }

    public RoomGroupServiceImpl(IRoomGroupDao roomGroupDao, IRoomDao roomDao) {
        this.roomGroupDao = roomGroupDao;
        this.roomDao = roomDao;
    }

    private RoomGroupType toRoomGroupType(String value) {
        try {
            return RoomGroupType.fromCode(value);
        } catch (IllegalArgumentException ex) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                    "type is invalid: " + value);
        }
    }

    private HotelerException duplicateCodeException(String code) {
        return this.errorService.createHotelerException(
                RoomGroupErrorCodeConstants.ROOM_GROUP_CODE_ALREADY_EXISTS_CODE, code);
    }

    private HotelerException badRequest(String message) {
        return this.errorService.createHotelerException(
                ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, message);
    }

    private void validateGroupId(String groupId) {
        try {
            UUID.fromString(groupId);
        } catch (IllegalArgumentException ex) {
            throw this.badRequest("groupId is invalid: " + groupId);
        }
    }

    private boolean isDuplicateKey(Throwable throwable) {
        var cause = throwable;
        while (cause != null) {
            if (cause instanceof DuplicateKeyException) {
                return true;
            }
            cause = cause.getCause();
        }
        return false;
    }
}
