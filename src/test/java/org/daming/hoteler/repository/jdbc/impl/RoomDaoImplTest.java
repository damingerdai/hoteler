package org.daming.hoteler.repository.jdbc.impl;

import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.constants.ErrorCodeConstants;
import org.daming.hoteler.pojo.Pageable;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomQuery;
import org.daming.hoteler.pojo.Sortable;
import org.daming.hoteler.pojo.enums.RoomStatus;
import org.daming.hoteler.service.IErrorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RoomDaoImplTest {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @Mock
    private IErrorService errorService;

    private RoomDaoImpl roomDao;

    @BeforeEach
    void setUp() {
        this.roomDao = new RoomDaoImpl(this.jdbcTemplate, this.errorService);
    }

    @Test
    void listShouldApplyFiltersPaginationAndSorting() {
        var room = new Room().setStatus(RoomStatus.InUsed);
        var pageable = new Pageable(2, 10);
        var sortable = new Sortable("price", "asc");

        this.roomDao.list(room, "101", pageable, sortable);

        verify(this.jdbcTemplate).query(
                eq("select id, roomname, status, price, group_id from rooms where deleted_at is null and status = ? "
                        + "and roomname ilike ? escape '\\' order by price ASC, id asc limit ? offset ?"),
                any(RowMapper.class),
                eq(RoomStatus.InUsed.getId()),
                eq("%101%"),
                eq(10),
                eq(10));
    }

    @Test
    void listShouldUseDefaultOrderAndEscapeLikeWildcards() {
        var sortable = new Sortable();
        sortable.setOrderBy(" ");

        this.roomDao.list(null, " 50%_off\\ ", null, sortable);

        verify(this.jdbcTemplate).query(
                eq("select id, roomname, status, price, group_id from rooms where deleted_at is null "
                        + "and roomname ilike ? escape '\\' order by create_dt desc, update_dt desc"),
                any(RowMapper.class),
                eq("%50\\%\\_off\\\\%"));
    }

    @Test
    void countShouldApplySameFiltersWithoutPagination() {
        var room = new Room().setStatus(RoomStatus.NoUse);

        var count = this.roomDao.count(room, "101");

        assertEquals(0, count);
        verify(this.jdbcTemplate).queryForObject(
                eq("select count(*) from rooms where deleted_at is null and status = ? "
                        + "and roomname ilike ? escape '\\'"),
                eq(Integer.class),
                eq(RoomStatus.NoUse.getId()),
                eq("%101%"));
    }

    @Test
    void listShouldFilterByGroupIdAndStatus() {
        var groupId = "550e8400-e29b-41d4-a716-446655440000";
        var query = new RoomQuery().setStatus(RoomStatus.NoUse).setGroupId(groupId);

        this.roomDao.listByQuery(query, null, new Pageable(1, 10), new Sortable());

        verify(this.jdbcTemplate).query(
                eq("select id, roomname, status, price, group_id from rooms where deleted_at is null "
                        + "and status = ? and group_id = ?::uuid order by create_dt desc, update_dt desc limit ? offset ?"),
                any(RowMapper.class),
                eq(RoomStatus.NoUse.getId()),
                eq(groupId),
                eq(10),
                eq(0));
    }

    @Test
    void countShouldFilterUngroupedRooms() {
        var query = new RoomQuery().setUngrouped(true);

        var count = this.roomDao.countByQuery(query, null);

        assertEquals(0, count);
        verify(this.jdbcTemplate).queryForObject(
                eq("select count(*) from rooms where deleted_at is null and group_id is null"),
                eq(Integer.class),
                any(Object[].class));
    }

    @Test
    void listShouldRejectUnsupportedOrderByColumn() {
        var expected = new HotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                "Unsupported order by column: password");
        when(this.errorService.createHotelerException(
                ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                "Unsupported order by column: password")).thenReturn(expected);
        var sortable = new Sortable("password", "desc");

        var thrown = assertThrows(HotelerException.class,
                () -> this.roomDao.list(new Room(), null, null, sortable));

        assertSame(expected, thrown);
    }
}
