package org.daming.hoteler.repository.jdbc.impl;

import org.daming.hoteler.pojo.RoomGroupDashboardRow;
import org.daming.hoteler.pojo.enums.RoomGroupType;
import org.daming.hoteler.service.IErrorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoomGroupDaoImplTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private IErrorService errorService;

    private RoomGroupDaoImpl roomGroupDao;

    @BeforeEach
    void setUp() {
        this.roomGroupDao = new RoomGroupDaoImpl(this.jdbcTemplate);
        this.roomGroupDao.setErrorService(this.errorService);
    }

    @Test
    void dashboardShouldAggregateInSqlAndLoadRoomsForNonDeletedGroups() {
        var row = new RoomGroupDashboardRow(
                "550e8400-e29b-41d4-a716-446655440000",
                "FLOOR", "F01", "1st Floor", 1,
                10, 4, 2, 3, 1);
        when(this.jdbcTemplate.query(anyString(), any(RowMapper.class), any(Object[].class)))
                .thenReturn(List.of(row), List.of());

        var result = this.roomGroupDao.dashboard(RoomGroupType.FLOOR, true);

        assertEquals(1, result.size());
        assertTrue(result.get(0).getRooms().isEmpty());

        var sqlCaptor = ArgumentCaptor.forClass(String.class);
        verify(this.jdbcTemplate, times(2))
                .query(sqlCaptor.capture(), any(RowMapper.class), any(Object[].class));
        var sqls = sqlCaptor.getAllValues();
        assertTrue(sqls.get(0).contains("COUNT(r.id) FILTER (WHERE r.status = 0) AS vacant"));
        assertTrue(sqls.get(0).contains("LEFT JOIN rooms r ON r.group_id = rg.id AND r.deleted_at IS NULL"));
        assertTrue(sqls.get(0).contains("WHERE rg.deleted_at IS NULL"));
        assertTrue(sqls.get(0).contains("AND rg.type = ?"));
        assertTrue(sqls.get(0).contains("AND rg.active = ?"));
        assertTrue(sqls.get(1).contains("FROM rooms r"));
        assertTrue(sqls.get(1).contains("INNER JOIN room_groups rg ON rg.id = r.group_id"));
        assertTrue(sqls.get(1).contains("WHERE r.deleted_at IS NULL AND rg.deleted_at IS NULL"));
        assertTrue(sqls.get(1).contains("AND rg.type = ?"));
        assertTrue(sqls.get(1).contains("AND rg.active = ?"));
    }
}
