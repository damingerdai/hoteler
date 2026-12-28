package org.daming.hoteler.pojo;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.daming.hoteler.pojo.enums.RoomStatus;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

/**
 * 房间列表查询条件
 *
 * @author gming001
 */
public class RoomQuery implements Serializable {

    @Serial
    private static final long serialVersionUID = -182082371339657685L;

    private RoomStatus status;

    private String groupId;

    private Boolean ungrouped;

    public RoomStatus getStatus() {
        return status;
    }

    public RoomQuery setStatus(RoomStatus status) {
        this.status = status;
        return this;
    }

    public String getGroupId() {
        return groupId;
    }

    public RoomQuery setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    public Boolean getUngrouped() {
        return ungrouped;
    }

    public RoomQuery setUngrouped(Boolean ungrouped) {
        this.ungrouped = ungrouped;
        return this;
    }

    public RoomQuery() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RoomQuery that)) return false;
        return status == that.status
                && Objects.equals(groupId, that.groupId)
                && Objects.equals(ungrouped, that.ungrouped);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, groupId, ungrouped);
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("status", status)
                .append("groupId", groupId)
                .append("ungrouped", ungrouped)
                .toString();
    }
}
