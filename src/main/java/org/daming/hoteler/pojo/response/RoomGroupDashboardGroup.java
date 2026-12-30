package org.daming.hoteler.pojo.response;

import org.daming.hoteler.pojo.enums.RoomGroupType;

import java.util.Objects;

/**
 * 分组 dashboard 中的分组信息
 *
 * @author gming001
 */
public class RoomGroupDashboardGroup {

    private String id;

    private RoomGroupType type;

    private String code;

    private String name;

    private int sortOrder;

    public String getId() {
        return id;
    }

    public RoomGroupDashboardGroup setId(String id) {
        this.id = id;
        return this;
    }

    public RoomGroupType getType() {
        return type;
    }

    public RoomGroupDashboardGroup setType(RoomGroupType type) {
        this.type = type;
        return this;
    }

    public String getCode() {
        return code;
    }

    public RoomGroupDashboardGroup setCode(String code) {
        this.code = code;
        return this;
    }

    public String getName() {
        return name;
    }

    public RoomGroupDashboardGroup setName(String name) {
        this.name = name;
        return this;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public RoomGroupDashboardGroup setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }

    public RoomGroupDashboardGroup() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RoomGroupDashboardGroup that)) return false;
        return sortOrder == that.sortOrder
                && Objects.equals(id, that.id)
                && type == that.type
                && Objects.equals(code, that.code)
                && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, type, code, name, sortOrder);
    }
}
