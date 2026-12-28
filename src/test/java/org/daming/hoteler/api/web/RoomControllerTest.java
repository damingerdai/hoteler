package org.daming.hoteler.api.web;

import org.daming.hoteler.api.advice.HotelerExceptionHandler;
import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.constants.ErrorCodeConstants;
import org.daming.hoteler.pojo.Pageable;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomQuery;
import org.daming.hoteler.pojo.Sortable;
import org.daming.hoteler.pojo.enums.RoomStatus;
import org.daming.hoteler.pojo.enums.converter.RoomStatusConverter;
import org.daming.hoteler.service.IErrorService;
import org.daming.hoteler.service.IRoomGroupService;
import org.daming.hoteler.service.IRoomService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.convert.ApplicationConversionService;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class RoomControllerTest {

    @Mock
    private IRoomService roomService;

    @Mock
    private IRoomGroupService roomGroupService;

    @Mock
    private IErrorService errorService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        var conversionService = new ApplicationConversionService();
        conversionService.addConverter(new RoomStatusConverter());
        this.mockMvc = MockMvcBuilders
                .standaloneSetup(new RoomController(this.roomService, this.roomGroupService, this.errorService))
                .setControllerAdvice(new HotelerExceptionHandler())
                .setConversionService(conversionService)
                .build();
    }

    @Test
    void listShouldPassPaginationSortingAndKeyword() throws Exception {
        var room = new Room().setId(1L).setRoomname("101").setPrice(100).setStatus(RoomStatus.NoUse);
        when(this.roomService.listByQuery(any(RoomQuery.class), eq("101"), any(Pageable.class), any(Sortable.class)))
                .thenReturn(List.of(room));
        when(this.roomService.countByQuery(any(RoomQuery.class), eq("101"))).thenReturn(1);

        this.mockMvc.perform(get("/api/v1/rooms")
                        .param("pageNo", "2")
                        .param("pageSize", "5")
                        .param("orderBy", "price")
                        .param("sortType", "asc")
                        .param("q", " 101 "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(1))
                .andExpect(jsonPath("$.data[0].id").value("1"))
                .andExpect(jsonPath("$.data[0].roomname").value("101"));

        var queryCaptor = ArgumentCaptor.forClass(RoomQuery.class);
        var pageableCaptor = ArgumentCaptor.forClass(Pageable.class);
        var sortableCaptor = ArgumentCaptor.forClass(Sortable.class);
        verify(this.roomService).listByQuery(queryCaptor.capture(), eq("101"), pageableCaptor.capture(), sortableCaptor.capture());
        assertNull(queryCaptor.getValue().getStatus());
        assertEquals(2, pageableCaptor.getValue().getPageNo());
        assertEquals(5, pageableCaptor.getValue().getPageSize());
        assertEquals("price", sortableCaptor.getValue().getOrderBy());
        assertEquals("asc", sortableCaptor.getValue().getOrderDir());
    }

    @Test
    void listShouldUseDefaultsWhenPaginationAndSortingAreOmitted() throws Exception {
        when(this.roomService.listByQuery(any(RoomQuery.class), eq(null), any(Pageable.class), any(Sortable.class)))
                .thenReturn(List.of());
        when(this.roomService.countByQuery(any(RoomQuery.class), eq(null))).thenReturn(0);

        this.mockMvc.perform(get("/api/v1/rooms").param("q", "  "))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0));

        var pageableCaptor = ArgumentCaptor.forClass(Pageable.class);
        var sortableCaptor = ArgumentCaptor.forClass(Sortable.class);
        verify(this.roomService).listByQuery(any(RoomQuery.class), eq(null), pageableCaptor.capture(), sortableCaptor.capture());
        assertEquals(1, pageableCaptor.getValue().getPageNo());
        assertEquals(10, pageableCaptor.getValue().getPageSize());
        assertNull(sortableCaptor.getValue().getOrderBy());
        assertEquals("desc", sortableCaptor.getValue().getOrderDir());
    }

    @Test
    void listShouldFilterByGroupIdAndStatus() throws Exception {
        var groupId = "550e8400-e29b-41d4-a716-446655440000";
        when(this.roomService.listByQuery(any(RoomQuery.class), eq(null), any(Pageable.class), any(Sortable.class)))
                .thenReturn(List.of());
        when(this.roomService.countByQuery(any(RoomQuery.class), eq(null))).thenReturn(0);

        this.mockMvc.perform(get("/api/v1/rooms").param("groupId", groupId).param("status", "1"))
                .andExpect(status().isOk());

        var queryCaptor = ArgumentCaptor.forClass(RoomQuery.class);
        verify(this.roomService).listByQuery(queryCaptor.capture(), eq(null), any(Pageable.class), any(Sortable.class));
        assertEquals(groupId, queryCaptor.getValue().getGroupId());
        assertEquals(RoomStatus.NoUse, queryCaptor.getValue().getStatus());
    }

    @Test
    void listShouldFilterUngroupedRooms() throws Exception {
        when(this.roomService.listByQuery(any(RoomQuery.class), eq(null), any(Pageable.class), any(Sortable.class)))
                .thenReturn(List.of());
        when(this.roomService.countByQuery(any(RoomQuery.class), eq(null))).thenReturn(0);

        this.mockMvc.perform(get("/api/v1/rooms").param("ungrouped", "true"))
                .andExpect(status().isOk());

        var queryCaptor = ArgumentCaptor.forClass(RoomQuery.class);
        verify(this.roomService).listByQuery(queryCaptor.capture(), eq(null), any(Pageable.class), any(Sortable.class));
        assertEquals(Boolean.TRUE, queryCaptor.getValue().getUngrouped());
        assertNull(queryCaptor.getValue().getGroupId());
    }

    @Test
    void listShouldRejectInvalidGroupId() throws Exception {
        when(this.errorService.createHotelerException(eq(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE), any(Object[].class)))
                .thenReturn(new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "invalid group id"));

        this.mockMvc.perform(get("/api/v1/rooms").param("groupId", "not-a-uuid"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.error.code").value("ERR-" + ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE));

        verifyNoInteractions(this.roomService);
    }

    @Test
    void listShouldRejectInvalidPagination() throws Exception {
        when(this.errorService.createHotelerException(eq(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE), any(Object[].class)))
                .thenReturn(new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE, "invalid page size"));

        this.mockMvc.perform(get("/api/v1/rooms").param("pageSize", "0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.error.code").value("ERR-" + ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE));

        verifyNoInteractions(this.roomService);
    }
}
