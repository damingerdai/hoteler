package org.daming.hoteler.repository.jdbc.impl;

import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.base.logger.SqlLoggerUtil;
import org.daming.hoteler.constants.ErrorCodeConstants;
import org.daming.hoteler.pojo.Pageable;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomQuery;
import org.daming.hoteler.pojo.Sortable;
import org.daming.hoteler.pojo.enums.RoomStatus;
import org.daming.hoteler.pojo.enums.SortType;
import org.daming.hoteler.repository.jdbc.IRoomDao;
import org.daming.hoteler.service.IErrorService;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/**
 * room dao implement
 *
 * @author gming001
 * @create 2020-12-23 12:43
 **/
@Repository
public class RoomDaoImpl implements IRoomDao {

    private static final String DEFAULT_OPERATOR = "system";

    private static final Map<String, String> ORDER_BY_COLUMNS = Map.ofEntries(
            Map.entry("id", "id"),
            Map.entry("roomname", "roomname"),
            Map.entry("roomName", "roomname"),
            Map.entry("price", "price"),
            Map.entry("status", "status"),
            Map.entry("createDt", "create_dt"),
            Map.entry("create_dt", "create_dt"),
            Map.entry("updateDt", "update_dt"),
            Map.entry("update_dt", "update_dt")
    );

    private JdbcTemplate jdbcTemplate;
    private IErrorService errorService;

    @Override
    public Room get(long id) {
        var in = Instant.now();
        var sql = "select id, roomname, status, price, group_id from rooms where id = ? and deleted_at is null limit 1";
        var params = new Object[] { id };
        try {
            return this.jdbcTemplate.query(sql, (rs) -> {
                while (rs.next()) {
                    return this.convertRoomFromResultSet(rs);
                }
                return null;
            }, params);
        } catch (Exception ex) {
            SqlLoggerUtil.logSqlException(sql, params, ex);
            throw this.errorService.createSqlHotelerException(ex, sql);
        } finally {
            SqlLoggerUtil.logSql(sql, params, Duration.between(in, Instant.now()));
        }

    }

    @Override
    public List<Room> list(Room room) {
        var query = new RoomQuery();
        if (Objects.nonNull(room)) {
            query.setStatus(room.getStatus());
        }
        return this.listByQuery(query, null, null, null);
    }

    @Override
    public List<Room> list(Room room, Pageable pageable, Sortable sortable) throws HotelerException {
        return this.list(room, null, pageable, sortable);
    }

    @Override
    public List<Room> list(Room room, String q, Pageable pageable, Sortable sortable) throws HotelerException {
        var query = new RoomQuery();
        if (Objects.nonNull(room)) {
            query.setStatus(room.getStatus());
        }
        return this.listByQuery(query, q, pageable, sortable);
    }

    @Override
    public List<Room> listByQuery(RoomQuery query, String q, Pageable pageable, Sortable sortable) throws HotelerException {
        var in = Instant.now();
        var whereSql = new ArrayList<String>();
        var paramsList = new ArrayList<Object>();
        this.appendRoomFilters(whereSql, paramsList, query, q);

        var sqlBuilder = new StringBuilder("select id, roomname, status, price, group_id from rooms where ");
        sqlBuilder.append(String.join(" and ", whereSql));
        this.appendOrderBy(sqlBuilder, sortable);
        if (Objects.nonNull(pageable)) {
            sqlBuilder.append(" limit ? offset ?");
            paramsList.add(pageable.toLimit());
            paramsList.add(pageable.toOffset());
        }

        var sql = sqlBuilder.toString();
        var params = paramsList.toArray();
        try {
            return this.jdbcTemplate.query(sql, (rs, i) -> this.convertRoomFromResultSet(rs), params);
        } catch (Exception ex) {
            SqlLoggerUtil.logSqlException(sql, params, ex);
            throw this.errorService.createSqlHotelerException(ex, sql);
        } finally {
            SqlLoggerUtil.logSql(sql, params, Duration.between(in, Instant.now()));
        }
    }

    @Override
    public int count(Room room, String q) throws HotelerException {
        var query = new RoomQuery();
        if (Objects.nonNull(room)) {
            query.setStatus(room.getStatus());
        }
        return this.countByQuery(query, q);
    }

    @Override
    public int countByQuery(RoomQuery query, String q) throws HotelerException {
        var in = Instant.now();
        var whereSql = new ArrayList<String>();
        var paramsList = new ArrayList<Object>();
        this.appendRoomFilters(whereSql, paramsList, query, q);

        var sql = "select count(*) from rooms where " + String.join(" and ", whereSql);
        var params = paramsList.toArray();
        try {
            var count = this.jdbcTemplate.queryForObject(sql, Integer.class, params);
            return Objects.requireNonNullElse(count, 0);
        } catch (Exception ex) {
            SqlLoggerUtil.logSqlException(sql, params, ex);
            throw this.errorService.createSqlHotelerException(ex, sql);
        } finally {
            SqlLoggerUtil.logSql(sql, params, Duration.between(in, Instant.now()));
        }
    }

    @Override
    public List<Room> list() {
        var in = Instant.now();
        var sql = "select id, roomname, status, price, group_id from rooms where deleted_at is null order by create_dt desc, update_dt desc";
        try {
            return this.jdbcTemplate.query(sql, (rs, i) -> this.convertRoomFromResultSet(rs));
        } catch (Exception ex) {
            SqlLoggerUtil.logSqlException(sql, null, ex);
            throw this.errorService.createSqlHotelerException(ex, sql);
        } finally {
            SqlLoggerUtil.logSql(sql, null, Duration.between(in, Instant.now()));
        }

    }

    @Override
    public int assignGroup(long roomId, String groupId, String operator) {
        var in = Instant.now();
        var defaultOperator = Objects.requireNonNullElse(operator, DEFAULT_OPERATOR);
        String sql;
        Object[] params;
        if (groupId == null) {
            sql = """
                UPDATE rooms
                SET group_id = NULL, update_dt = now(), update_user = ?
                WHERE id = ? AND deleted_at IS NULL
            """;
            params = new Object[] { defaultOperator, roomId };
        } else {
            sql = """
                UPDATE rooms
                SET group_id = ?::uuid, update_dt = now(), update_user = ?
                WHERE id = ? AND deleted_at IS NULL
            """;
            params = new Object[] { groupId, defaultOperator, roomId };
        }
        try {
            return this.jdbcTemplate.update(sql, params);
        } catch (Exception ex) {
            SqlLoggerUtil.logSqlException(sql, params, ex);
            throw this.errorService.createSqlHotelerException(ex, sql);
        } finally {
            SqlLoggerUtil.logSql(sql, params, Duration.between(in, Instant.now()));
        }
    }

    @Override
    public int clearGroupByGroupId(String groupId, String operator) {
        var in = Instant.now();
        var sql = """
            UPDATE rooms
            SET group_id = NULL, update_dt = now(), update_user = ?
            WHERE group_id = ?::uuid AND deleted_at IS NULL
        """;
        var defaultOperator = Objects.requireNonNullElse(operator, DEFAULT_OPERATOR);
        var params = new Object[] { defaultOperator, groupId };
        try {
            return this.jdbcTemplate.update(sql, params);
        } catch (Exception ex) {
            SqlLoggerUtil.logSqlException(sql, params, ex);
            throw this.errorService.createSqlHotelerException(ex, sql);
        } finally {
            SqlLoggerUtil.logSql(sql, params, Duration.between(in, Instant.now()));
        }
    }

    private void appendRoomFilters(List<String> whereSql, List<Object> params, RoomQuery query, String q) {
        whereSql.add("deleted_at is null");
        if (Objects.nonNull(query) && Objects.nonNull(query.getStatus())) {
            whereSql.add("status = ?");
            params.add(query.getStatus().getId());
        }
        if (Objects.nonNull(query) && Objects.nonNull(query.getGroupId()) && !query.getGroupId().isBlank()) {
            whereSql.add("group_id = ?::uuid");
            params.add(query.getGroupId().trim());
        }
        if (Objects.nonNull(query) && Boolean.TRUE.equals(query.getUngrouped())) {
            whereSql.add("group_id is null");
        }
        if (Objects.nonNull(q) && !q.isBlank()) {
            whereSql.add("roomname ilike ? escape '\\'");
            params.add(this.toLikePattern(q));
        }
    }

    private void appendOrderBy(StringBuilder sqlBuilder, Sortable sortable) {
        String column = null;
        if (Objects.nonNull(sortable) && Objects.nonNull(sortable.getOrderBy()) && !sortable.getOrderBy().isBlank()) {
            column = this.resolveOrderByColumn(sortable.getOrderBy());
        }
        if (Objects.isNull(column)) {
            sqlBuilder.append(" order by create_dt desc, update_dt desc");
            return;
        }
        var orderDir = SortType.DESC.name();
        if (Objects.nonNull(sortable.getOrderDir()) && !sortable.getOrderDir().isBlank()) {
            try {
                orderDir = SortType.valueOf(sortable.getOrderDir().trim().toUpperCase(Locale.ROOT)).name();
            } catch (IllegalArgumentException ex) {
                orderDir = SortType.DESC.name();
            }
        }
        sqlBuilder.append(" order by ").append(column).append(" ").append(orderDir);
        if (!"id".equals(column)) {
            sqlBuilder.append(", id asc");
        }
    }

    private String resolveOrderByColumn(String rawOrderBy) {
        var column = ORDER_BY_COLUMNS.get(rawOrderBy.trim());
        if (Objects.isNull(column)) {
            throw this.errorService.createHotelerException(ErrorCodeConstants.BAD_REQUEST_ERROR_CODEE,
                    "Unsupported order by column: " + rawOrderBy);
        }
        return column;
    }

    private String toLikePattern(String q) {
        var escaped = q.trim()
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_");
        return "%" + escaped + "%";
    }

    private Room convertRoomFromResultSet(ResultSet rs) throws SQLException {
        var room = new Room()
                .setId(rs.getLong("id"))
                .setRoomname(rs.getString("roomname"))
                .setStatus(RoomStatus.getInstance(rs.getInt("status")))
                .setPrice(rs.getDouble("price"))
                .setGroupId(rs.getString("group_id"));
        return room;
    }

    public RoomDaoImpl(JdbcTemplate jdbcTemplate, IErrorService errorService) {
        super();
        this.jdbcTemplate = jdbcTemplate;
        this.errorService = errorService;
    }
}
