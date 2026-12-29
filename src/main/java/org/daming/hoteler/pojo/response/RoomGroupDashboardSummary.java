package org.daming.hoteler.pojo.response;

import java.util.Objects;

/**
 * 分组 dashboard 中的房间状态汇总
 *
 * @author gming001
 */
public class RoomGroupDashboardSummary {

    private int total;

    private int vacant;

    private int reserved;

    private int occupied;

    private int cleaning;

    public int getTotal() {
        return total;
    }

    public RoomGroupDashboardSummary setTotal(int total) {
        this.total = total;
        return this;
    }

    public int getVacant() {
        return vacant;
    }

    public RoomGroupDashboardSummary setVacant(int vacant) {
        this.vacant = vacant;
        return this;
    }

    public int getReserved() {
        return reserved;
    }

    public RoomGroupDashboardSummary setReserved(int reserved) {
        this.reserved = reserved;
        return this;
    }

    public int getOccupied() {
        return occupied;
    }

    public RoomGroupDashboardSummary setOccupied(int occupied) {
        this.occupied = occupied;
        return this;
    }

    public int getCleaning() {
        return cleaning;
    }

    public RoomGroupDashboardSummary setCleaning(int cleaning) {
        this.cleaning = cleaning;
        return this;
    }

    public RoomGroupDashboardSummary() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RoomGroupDashboardSummary that)) return false;
        return total == that.total
                && vacant == that.vacant
                && reserved == that.reserved
                && occupied == that.occupied
                && cleaning == that.cleaning;
    }

    @Override
    public int hashCode() {
        return Objects.hash(total, vacant, reserved, occupied, cleaning);
    }
}
