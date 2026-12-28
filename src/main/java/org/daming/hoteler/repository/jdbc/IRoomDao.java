package org.daming.hoteler.repository.jdbc;

import org.daming.hoteler.base.exceptions.HotelerException;
import org.daming.hoteler.pojo.Pageable;
import org.daming.hoteler.pojo.Room;
import org.daming.hoteler.pojo.RoomQuery;
import org.daming.hoteler.pojo.Sortable;

import java.util.List;

/**
 * room dao
 *
 * @author gming001
 * @create 2020-12-23 12:42
 **/
public interface IRoomDao {

    Room get(long id);

    List<Room> list(Room room);

    List<Room> list(Room room, Pageable pageable, Sortable sortable) throws HotelerException;

    List<Room> list(Room room, String q, Pageable pageable, Sortable sortable) throws HotelerException;

    List<Room> listByQuery(RoomQuery query, String q, Pageable pageable, Sortable sortable) throws HotelerException;

    int count(Room room, String q) throws HotelerException;

    int countByQuery(RoomQuery query, String q) throws HotelerException;

    List<Room> list();

    /**
     * 更新指定房间的分组关联；{@code groupId} 为 {@code null} 时表示移除分组。
     * 只更新未删除的房间，房间本身不删除。
     *
     * @param roomId 房间 ID
     * @param groupId 分组 ID，可为 {@code null}
     * @param operator 当前操作人，可为 {@code null}
     * @return 受影响行数；0 表示房间不存在或已删除
     */
    int assignGroup(long roomId, String groupId, String operator);

    default int assignGroup(long roomId, String groupId) {
        return this.assignGroup(roomId, groupId, null);
    }

    /**
     * 清除指定分组下所有房间的分组关联（{@code rooms.group_id = NULL}），房间本身不删除。
     *
     * @param groupId 分组 ID
     * @param operator 当前操作人，可为 {@code null}
     * @return 受影响行数
     */
    int clearGroupByGroupId(String groupId, String operator);

    default int clearGroupByGroupId(String groupId) {
        return this.clearGroupByGroupId(groupId, null);
    }
}
