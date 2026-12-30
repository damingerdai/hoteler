package org.daming.hoteler.api.web;

import org.daming.hoteler.api.advice.HotelerExceptionHandler;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomGroupDashboardRow;
import org.daming.hoteler.pojo.converter.StringToRoomGroupTypeConverter;
import org.daming.hoteler.pojo.enums.RoomGroupType;
import org.daming.hoteler.pojo.enums.RoomStatus;
import org.daming.hoteler.service.IErrorService;
import org.daming.hoteler.service.IRoomGroupService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.convert.ApplicationConversionService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class RoomGroupControllerTest {

    @Mock
    private IRoomGroupService roomGroupService;

    @Mock
    private IErrorService errorService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        var conversionService = new ApplicationConversionService();
        conversionService.addConverter(new StringToRoomGroupTypeConverter());
        this.mockMvc = MockMvcBuilders
                .standaloneSetup(new RoomGroupController(this.roomGroupService, this.errorService))
                .setControllerAdvice(new HotelerExceptionHandler())
                .setConversionService(conversionService)
                .build();
    }

    @Test
    void dashboardShouldReturnGroupedRoomsAndSummary() throws Exception {
        var row = new RoomGroupDashboardRow(
                "550e8400-e29b-41d4-a716-446655440000",
                "FLOOR", "F01", "1st Floor", 1,
                10, 4, 2, 3, 1);
        row.setRooms(List.of(new Room()
                .setId(101L)
                .setRoomname("101")
                .setStatus(RoomStatus.NoUse)
                .setPrice(288.0)
                .setGroupId(row.getGroupId())));
        when(this.roomGroupService.dashboard(null, null)).thenReturn(List.of(row));

        this.mockMvc.perform(get("/api/v1/room-groups/dashboard"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value(200))
                .andExpect(jsonPath("$.data[0].group.id").value(row.getGroupId()))
                .andExpect(jsonPath("$.data[0].group.type").value("FLOOR"))
                .andExpect(jsonPath("$.data[0].group.code").value("F01"))
                .andExpect(jsonPath("$.data[0].group.name").value("1st Floor"))
                .andExpect(jsonPath("$.data[0].group.sortOrder").value(1))
                .andExpect(jsonPath("$.data[0].summary.total").value(10))
                .andExpect(jsonPath("$.data[0].summary.vacant").value(4))
                .andExpect(jsonPath("$.data[0].summary.reserved").value(2))
                .andExpect(jsonPath("$.data[0].summary.occupied").value(3))
                .andExpect(jsonPath("$.data[0].summary.cleaning").value(1))
                .andExpect(jsonPath("$.data[0].rooms[0].id").value("101"))
                .andExpect(jsonPath("$.data[0].rooms[0].roomname").value("101"))
                .andExpect(jsonPath("$.data[0].rooms[0].status").value(RoomStatus.NoUse.getId()))
                .andExpect(jsonPath("$.data[0].rooms[0].groupId").value(row.getGroupId()));
    }

    @Test
    void dashboardShouldSupportTypeAndActiveFilters() throws Exception {
        when(this.roomGroupService.dashboard(RoomGroupType.ZONE, true)).thenReturn(List.of());

        this.mockMvc.perform(get("/api/v1/room-groups/dashboard")
                        .param("type", "zone")
                        .param("active", "true"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data").isEmpty());

        verify(this.roomGroupService).dashboard(RoomGroupType.ZONE, true);
    }
}
