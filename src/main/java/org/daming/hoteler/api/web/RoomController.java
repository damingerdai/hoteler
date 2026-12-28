package org.daming.hoteler.api.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.daming.hoteler.base.context.ThreadLocalContextHolder;
import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.base.logger.LoggerManager;
import org.daming.hoteler.constants.ErrorCodeConstants;
import org.daming.hoteler.pojo.Pageable;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomQuery;
import org.daming.hoteler.pojo.Sortable;
import org.daming.hoteler.pojo.enums.RoomStatus;
import org.daming.hoteler.pojo.enums.SortType;
import org.daming.hoteler.pojo.request.AssignRoomGroupRequest;
import org.daming.hoteler.pojo.request.CreateRoomRequest;
import org.daming.hoteler.pojo.request.UpdateRoomRequest;
import org.daming.hoteler.pojo.response.CommonResponse;
import org.daming.hoteler.pojo.response.DataResponse;
import org.daming.hoteler.pojo.response.ListPageResponse;
import org.daming.hoteler.service.IErrorService;
import org.daming.hoteler.service.IRoomGroupService;
import org.daming.hoteler.service.IRoomService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * room controller
 *
 * @author gming001
 * @create 2020-12-22 23:40
 **/
@Tag(name = "房间 controller")
@RestController
@RequestMapping("api/v1")
public class RoomController {

    private static final int MAX_PAGE_SIZE = 100;

    private final IRoomService roomService;
    private final IRoomGroupService roomGroupService;
    private final IErrorService errorService;

    @Operation(
            summary = "创建房间",
            description = "新增一个房间，初始状态默认为未使用（NoUse），返回新创建的房间 ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "创建成功，返回房间 ID",
                    content = @Content(schema = @Schema(implementation = DataResponse.class))),
            @ApiResponse(responseCode = "400", description = "请求参数无效",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class))),
            @ApiResponse(responseCode = "401", description = "未认证或 Token 无效")
    })
    @PostMapping("room")
    public CommonResponse create(
            @RequestBody CreateRoomRequest request) {
        var room = new Room().setRoomname(request.getRoomname()).setStatus(RoomStatus.NoUse).setPrice(request.getPrice());
        roomService.create(room);
        var roomId = room.getId();
        return new DataResponse<String>(Long.toString(roomId));
    }

    @Operation(
            summary = "获取房间详情",
            description = "根据房间 ID 查询单个房间的详细信息"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功",
                    content = @Content(schema = @Schema(implementation = DataResponse.class))),
            @ApiResponse(responseCode = "404", description = "房间不存在",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class)))
    })
    @GetMapping("room/{id}")
    public DataResponse<Room> get(
            @Parameter(description = "房间 ID", required = true, example = "1")
            @PathVariable(value = "id")long id) {
        var room = this.roomService.get(id);
        return new DataResponse(room);
    }

    @Operation(
            summary = "获取房间列表",
            description = "支持按房间状态、所属分组（groupId）或未分组（ungrouped=true）过滤，"
                    + "以及房间名称模糊查询（q）、分页、排序查询房间列表"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功",
                    content = @Content(schema = @Schema(implementation = ListPageResponse.class))),
            @ApiResponse(responseCode = "400", description = "查询参数不合法",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class)))
    })
    @GetMapping("rooms")
    public ListPageResponse<Room> list(
            @Parameter(description = "房间状态筛选（可选）")
            @RequestParam(required = false) Optional<RoomStatus> status,
            @Parameter(description = "页码，从 1 开始", example = "1")
            @RequestParam(required = false, defaultValue = "1") Integer pageNo,
            @Parameter(description = "每页条数，最大 100", example = "10")
            @RequestParam(required = false, defaultValue = "10") Integer pageSize,
            @Parameter(description = "排序字段，支持 id、roomname、price、status、create_dt、update_dt", example = "price")
            @RequestParam(required = false) String orderBy,
            @Parameter(description = "排序方式（ASC/DESC）", example = "desc")
            @RequestParam(required = false, defaultValue = "desc") SortType sortType,
            @Parameter(description = "模糊查询关键字，按房间名称匹配", example = "101")
            @RequestParam(required = false) String q,
            @Parameter(description = "房间所属分组 ID（可选）", example = "550e8400-e29b-41d4-a716-446655440000")
            @RequestParam(required = false) String groupId,
            @Parameter(description = "是否仅查询未分组房间（可选）", example = "true")
            @RequestParam(required = false) Boolean ungrouped) {
        var actualPageNo = Objects.requireNonNullElse(pageNo, 1);
        var actualPageSize = Objects.requireNonNullElse(pageSize, 10);
        if (actualPageNo < 1) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                    "pageNo must be greater than or equal to 1");
        }
        if (actualPageSize < 1 || actualPageSize > MAX_PAGE_SIZE) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                    "pageSize must be between 1 and " + MAX_PAGE_SIZE);
        }
        var normalizedGroupId = groupId;
        if (Objects.nonNull(normalizedGroupId)) {
            normalizedGroupId = normalizedGroupId.trim();
            if (normalizedGroupId.isEmpty()) {
                throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                        "groupId must not be blank");
            }
            try {
                UUID.fromString(normalizedGroupId);
            } catch (IllegalArgumentException ex) {
                throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                        "groupId is invalid: " + normalizedGroupId);
            }
        }
        var filterUngrouped = Boolean.TRUE.equals(ungrouped);
        if (filterUngrouped && Objects.nonNull(normalizedGroupId)) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                    "groupId and ungrouped cannot be used together");
        }

        var query = new RoomQuery();
        status.ifPresent(query::setStatus);
        if (Objects.nonNull(normalizedGroupId)) {
            query.setGroupId(normalizedGroupId);
        }
        if (filterUngrouped) {
            query.setUngrouped(true);
        }
        var pageable = new Pageable(actualPageNo, actualPageSize);
        var sortable = new Sortable();
        sortable.setOrderBy(orderBy);
        sortable.setOrderDir(Objects.requireNonNullElse(sortType, SortType.DESC).name().toLowerCase());
        var keyword = Objects.nonNull(q) && !q.isBlank() ? q.trim() : null;
        var rooms = this.roomService.listByQuery(query, keyword, pageable, sortable);
        var count = this.roomService.countByQuery(query, keyword);
        return new ListPageResponse<>(rooms, count);
    }

    @Operation(
            summary = "更新房间信息",
            description = "根据房间 ID 更新房间名称、价格或状态"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "更新成功",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class))),
            @ApiResponse(responseCode = "400", description = "请求参数或业务状态异常",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class)))
    })
    @PutMapping("room")
    public CommonResponse update(@RequestBody UpdateRoomRequest request) throws HotelerException {
        var room = new Room().setId(request.getId()).setRoomname(request.getRoomname()).setPrice(request.getPrice()).setStatus(request.getStatus());
        this.roomService.update(room);
        return new CommonResponse();
    }

    @Operation(
            summary = "删除房间",
            description = "根据房间 ID 删除指定房间"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "删除成功",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class))),
            @ApiResponse(responseCode = "400", description = "删除失败或房间不存在",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class)))
    })
    @DeleteMapping("room/{roomId}")
    public CommonResponse delete(@PathVariable long roomId) throws HotelerException {
        this.roomService.delete(roomId);
        return new CommonResponse();
    }

    @Operation(
            summary = "将房间分配到分组",
            description = "把房间分配到指定分组；groupId 为 null 时表示移除房间的分组关联"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "分配成功，返回房间所属分组 ID",
                    content = @Content(schema = @Schema(implementation = DataResponse.class))),
            @ApiResponse(responseCode = "400", description = "请求参数无效，或房间/分组不存在、分组未启用",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class))),
            @ApiResponse(responseCode = "401", description = "未登录或登录态已失效")
    })
    @PutMapping("rooms/{roomId}/group")
    public CommonResponse assign(
            @Parameter(description = "房间 ID", required = true, example = "1")
            @PathVariable("roomId") Long roomId,
            @RequestBody AssignRoomGroupRequest assignRoomGroupRequest) throws HotelerException {
        try {
            var context = ThreadLocalContextHolder.get();
            var currentUser = context.getUser();
            if (Objects.isNull(currentUser)) {
                throw this.errorService.createHotelerException(ErrorCodeConstants.UNAUTHORIZED_ERROR_CODE);
            }
             this.roomGroupService.assignRoom(roomId, assignRoomGroupRequest, currentUser.getId());
            return new CommonResponse();
        } catch (HotelerException ex) {
            LoggerManager.getApiLogger().error("fail to assign room group", ex);
            throw ex;
        } catch (Exception ex) {
            LoggerManager.getApiLogger().error("fail to assign room group", ex);
            throw this.errorService.createHotelerException(ErrorCodeConstants.SYSTEM_ERROR_CODEE, ex.getMessage(), ex);
        }
    }


    public RoomController(IRoomService roomService, IRoomGroupService roomGroupService, IErrorService errorService) {
        super();
        this.roomService = roomService;
        this.roomGroupService = roomGroupService;
        this.errorService = errorService;
    }
}
