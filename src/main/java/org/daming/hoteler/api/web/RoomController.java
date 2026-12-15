package org.daming.hoteler.api.web;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.enums.RoomStatus;
import org.daming.hoteler.pojo.enums.SortType;
import org.daming.hoteler.pojo.request.CreateRoomRequest;
import org.daming.hoteler.pojo.request.UpdateRoomRequest;
import org.daming.hoteler.pojo.response.CommonResponse;
import org.daming.hoteler.pojo.response.DataResponse;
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


import java.util.Optional;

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

    private IRoomService roomService;

    @Operation(
            summary = "创建房间",
            description = "新增一个房间，初始状态默认为未使用（NoUse），返回新创建的房间 ID",
            security = { @SecurityRequirement(name = "bearer-key") }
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
            description = "根据房间 ID 查询单个房间的详细信息",
            security = { @SecurityRequirement(name = "bearer-key") }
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
            description = "支持按房间状态过滤及分页、排序查询房间列表",
            security = { @SecurityRequirement(name = "bearer-key") }
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "查询成功",
                    content = @Content(schema = @Schema(implementation = DataResponse.class)))
    })
    @GetMapping("rooms")
    public CommonResponse list(@Parameter(description = "房间状态筛选（可选）")
                                   @RequestParam Optional<RoomStatus> status,
                               @Parameter(description = "页码，从 1 开始", example = "1")
                                   @RequestParam(required = true, defaultValue = "1") Integer pageNo,
                               @Parameter(description = "每页条数", example = "10")
                                   @RequestParam(required = true, defaultValue = "10") Integer pageSize,
                               @Parameter(description = "排序字段", example = "price")
                                   @RequestParam(required = false) String orderBy,
                               @Parameter(description = "排序方式（注意检查默认值是否为合法枚举）", example = "desc")
                                   @RequestParam(required = false, defaultValue = "desc") SortType sortTypesortType
                               ) {

        var room = new Room();
        status.ifPresent(room::setStatus);
        var rooms = this.roomService.list(room);
        return new DataResponse<>(rooms);
    }

    @Operation(
            summary = "更新房间信息",
            description = "根据房间 ID 更新房间名称、价格或状态",
            security = { @SecurityRequirement(name = "bearer-key") }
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
            description = "根据房间 ID 删除指定房间",
            security = { @SecurityRequirement(name = "bearer-key") }
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "删除成功",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class))),
            @ApiResponse(responseCode = "400", description = "删除失败或房间不存在",
                    content = @Content(schema = @Schema(implementation = CommonResponse.class)))
    })
    @DeleteMapping("room/{id}")
    public CommonResponse delete(@PathVariable long id) throws HotelerException {
        this.roomService.delete(id);
        return new CommonResponse();
    }


    public RoomController(IRoomService roomService) {
        super();
        this.roomService = roomService;
    }
}
