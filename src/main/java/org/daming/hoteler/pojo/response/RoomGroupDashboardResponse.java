package org.daming.hoteler.pojo.response;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.daming.hoteler.pojo.Room;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 分组 dashboard 响应项
 *
 * @author gming001
 */
public class RoomGroupDashboardResponse {

    private RoomGroupDashboardGroup group;

    private RoomGroupDashboardSummary summary;

    private List<Room> rooms = new ArrayList<>();

    public RoomGroupDashboardGroup getGroup() {
        return group;
    }

    public RoomGroupDashboardResponse setGroup(RoomGroupDashboardGroup group) {
        this.group = group;
        return this;
    }

    public RoomGroupDashboardSummary getSummary() {
        return summary;
    }

    public RoomGroupDashboardResponse setSummary(RoomGroupDashboardSummary summary) {
        this.summary = summary;
        return this;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public RoomGroupDashboardResponse setRooms(List<Room> rooms) {
        this.rooms = rooms == null ? new ArrayList<>() : rooms;
        return this;
    }

    public RoomGroupDashboardResponse() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RoomGroupDashboardResponse that)) return false;
        return Objects.equals(group, that.group)
                && Objects.equals(summary, that.summary)
                && Objects.equals(rooms, that.rooms);
    }

    @Override
    public int hashCode() {
        return Objects.hash(group, summary, rooms);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("group", group)
                .append("summary", summary)
                .append("rooms", rooms)
                .toString();
    }
}
