package org.daming.hoteler.service.impl;

import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.constants.ErrorCodeConstants;
import org.daming.hoteler.constants.RoomGroupErrorCodeConstants;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomGroup;
import org.daming.hoteler.pojo.enums.RoomGroupType;
import org.daming.hoteler.pojo.request.AssignRoomGroupRequest;
import org.daming.hoteler.pojo.request.CreateRoomGroupRequest;
import org.daming.hoteler.repository.jdbc.IRoomDao;
import org.daming.hoteler.repository.jdbc.IRoomGroupDao;
import org.daming.hoteler.service.IErrorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoomGroupServiceImplTest {

    private static final String GROUP_ID = "0193b4c2-7f10-7a2b-8c3d-4e5f60718293";

    private static final String OPERATOR = "0193b4c2-7f10-7a2b-8c3d-4e5f60718294";

    private static final long ROOM_ID = 1L;

    @Mock
    private IRoomGroupDao roomGroupDao;

    @Mock
    private IRoomDao roomDao;

    @Mock
    private IErrorService errorService;

    private RoomGroupServiceImpl roomGroupService;

    @BeforeEach
    void setUp() {
        this.roomGroupService = new RoomGroupServiceImpl(roomGroupDao, roomDao);
        this.roomGroupService.setErrorService(errorService);
    }

    @Test
    void createShouldThrowWhenTypeAndCodeAlreadyExists() {
        var duplicate = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_CODE_ALREADY_EXISTS_CODE, "duplicate");
        var request = new CreateRoomGroupRequest("FLOOR", "F1", "1F", 1);
        when(this.roomGroupDao.existsByTypeAndCode(RoomGroupType.FLOOR, "F1")).thenReturn(true);
        when(this.errorService.createHotelerException(
                RoomGroupErrorCodeConstants.ROOM_GROUP_CODE_ALREADY_EXISTS_CODE, "F1")).thenReturn(duplicate);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.create(request, OPERATOR));

        assertSame(duplicate, thrown);
        verify(this.roomGroupDao, never()).create(any(RoomGroup.class), any());
    }

    @Test
    void createShouldThrowWhenTypeIsInvalid() {
        var badRequest = new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "bad request");
        var request = new CreateRoomGroupRequest("NOT_A_TYPE", "F1", "1F", 1);
        when(this.errorService.createHotelerException(
                ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "type is invalid: NOT_A_TYPE")).thenReturn(badRequest);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.create(request, OPERATOR));

        assertSame(badRequest, thrown);
        verifyNoInteractions(this.roomGroupDao);
    }

    @Test
    void createShouldPersistWhenTypeAndCodeIsUnique() {
        var request = new CreateRoomGroupRequest("floor", "F1", "1F", 1);
        when(this.roomGroupDao.existsByTypeAndCode(RoomGroupType.FLOOR, "F1")).thenReturn(false);
        when(this.roomGroupDao.create(any(RoomGroup.class), any())).thenReturn(GROUP_ID);

        var created = this.roomGroupService.create(request, OPERATOR);

        assertEquals(GROUP_ID, created.getId());
        assertEquals(RoomGroupType.FLOOR, created.getType());
        assertEquals("F1", created.getCode());
        assertEquals("1F", created.getName());
        assertEquals(1, created.getSortOrder());
        assertFalse(created.isActive());
    }

    @Test
    void createShouldMapDuplicateKeyToDuplicateCodeError() {
        var duplicate = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_CODE_ALREADY_EXISTS_CODE, "duplicate");
        var request = new CreateRoomGroupRequest("FLOOR", "F1", "1F", 1);
        when(this.roomGroupDao.existsByTypeAndCode(RoomGroupType.FLOOR, "F1")).thenReturn(false);
        when(this.roomGroupDao.create(any(RoomGroup.class), any()))
                .thenThrow(new DuplicateKeyException("uq_room_groups_type_code"));
        when(this.errorService.createHotelerException(
                RoomGroupErrorCodeConstants.ROOM_GROUP_CODE_ALREADY_EXISTS_CODE, "F1")).thenReturn(duplicate);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.create(request, OPERATOR));

        assertSame(duplicate, thrown);
    }

    @Test
    void deleteShouldClearRoomsAndSoftDeleteGroup() {
        var group = new RoomGroup();
        group.setId(GROUP_ID);
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.of(group));
        when(this.roomGroupDao.delete(GROUP_ID, OPERATOR)).thenReturn(1);

        this.roomGroupService.delete(GROUP_ID, OPERATOR);

        verify(this.roomDao).clearGroupByGroupId(GROUP_ID, OPERATOR);
        verify(this.roomGroupDao).delete(GROUP_ID, OPERATOR);
    }

    @Test
    void deleteShouldThrowWhenGroupNotFound() {
        var notFound = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE, "not found");
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.empty());
        when(this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE))
                .thenReturn(notFound);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.delete(GROUP_ID, OPERATOR));

        assertSame(notFound, thrown);
        verifyNoInteractions(this.roomDao);
    }

    @Test
    void deleteShouldThrowWhenGroupWasDeletedConcurrently() {
        var group = new RoomGroup();
        group.setId(GROUP_ID);
        var notFound = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE, "not found");
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.of(group));
        when(this.roomGroupDao.delete(GROUP_ID, OPERATOR)).thenReturn(0);
        when(this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE))
                .thenReturn(notFound);

        var thrown = assertThrows(HotelerException.class, () -> this.roomGroupService.delete(GROUP_ID, OPERATOR));

        assertSame(notFound, thrown);
        verify(this.roomDao).clearGroupByGroupId(GROUP_ID, OPERATOR);
    }

    @Test
    void assignRoomShouldAssignActiveGroup() {
        var group = new RoomGroup();
        group.setId(GROUP_ID);
        group.setActive(true);
        when(this.roomDao.get(ROOM_ID)).thenReturn(new Room().setId(ROOM_ID));
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.of(group));
        when(this.roomDao.assignGroup(ROOM_ID, GROUP_ID, OPERATOR)).thenReturn(1);

        var result = this.roomGroupService.assignRoom(ROOM_ID, new AssignRoomGroupRequest(GROUP_ID), OPERATOR);

        assertEquals(GROUP_ID, result);
        verify(this.roomDao).assignGroup(ROOM_ID, GROUP_ID, OPERATOR);
    }

    @Test
    void assignRoomShouldUnassignWhenGroupIdIsNull() {
        when(this.roomDao.get(ROOM_ID)).thenReturn(new Room().setId(ROOM_ID));
        when(this.roomDao.assignGroup(ROOM_ID, null, OPERATOR)).thenReturn(1);

        var result = this.roomGroupService.assignRoom(ROOM_ID, new AssignRoomGroupRequest(null), OPERATOR);

        assertNull(result);
        verify(this.roomDao).assignGroup(ROOM_ID, null, OPERATOR);
        verifyNoInteractions(this.roomGroupDao);
    }

    @Test
    void assignRoomShouldThrowWhenRoomNotFound() {
        var notFound = new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "room not found");
        when(this.roomDao.get(ROOM_ID)).thenReturn(null);
        when(this.errorService.createHotelerException(
                ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "room not found: " + ROOM_ID)).thenReturn(notFound);

        var thrown = assertThrows(HotelerException.class,
                () -> this.roomGroupService.assignRoom(ROOM_ID, new AssignRoomGroupRequest(GROUP_ID), OPERATOR));

        assertSame(notFound, thrown);
        verifyNoInteractions(this.roomGroupDao);
    }

    @Test
    void assignRoomShouldThrowWhenGroupNotFound() {
        var notFound = new HotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE, "not found");
        when(this.roomDao.get(ROOM_ID)).thenReturn(new Room().setId(ROOM_ID));
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.empty());
        when(this.errorService.createHotelerException(RoomGroupErrorCodeConstants.ROOM_GROUP_ERROR_NOT_FOUND_CODE))
                .thenReturn(notFound);

        var thrown = assertThrows(HotelerException.class,
                () -> this.roomGroupService.assignRoom(ROOM_ID, new AssignRoomGroupRequest(GROUP_ID), OPERATOR));

        assertSame(notFound, thrown);
        verify(this.roomDao, never()).assignGroup(ROOM_ID, GROUP_ID, OPERATOR);
    }

    @Test
    void assignRoomShouldThrowWhenGroupIsInactive() {
        var badRequest = new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "inactive");
        var group = new RoomGroup();
        group.setId(GROUP_ID);
        group.setActive(false);
        when(this.roomDao.get(ROOM_ID)).thenReturn(new Room().setId(ROOM_ID));
        when(this.roomGroupDao.get(GROUP_ID)).thenReturn(Optional.of(group));
        when(this.errorService.createHotelerException(
                ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "room group is not active: " + GROUP_ID))
                .thenReturn(badRequest);

        var thrown = assertThrows(HotelerException.class,
                () -> this.roomGroupService.assignRoom(ROOM_ID, new AssignRoomGroupRequest(GROUP_ID), OPERATOR));

        assertSame(badRequest, thrown);
        verify(this.roomDao, never()).assignGroup(ROOM_ID, GROUP_ID, OPERATOR);
    }

    @Test
    void assignRoomShouldThrowWhenGroupIdIsInvalid() {
        var badRequest = new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "invalid groupId");
        when(this.errorService.createHotelerException(
                ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "groupId is invalid: not-a-uuid"))
                .thenReturn(badRequest);

        var thrown = assertThrows(HotelerException.class,
                () -> this.roomGroupService.assignRoom(ROOM_ID, new AssignRoomGroupRequest("not-a-uuid"), OPERATOR));

        assertSame(badRequest, thrown);
        verifyNoInteractions(this.roomDao, this.roomGroupDao);
    }
}
