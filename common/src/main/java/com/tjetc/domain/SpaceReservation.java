package com.tjetc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SpaceReservation implements Serializable {
    private Integer id;
    private int spaceId;//车位ID
    private int userId;//用户ID
    private String startTime;//预约开始时间
    private String endTime;//预约结束时间
    private String reservationStatus;//状态: pending-待确认, confirmed-已确认, cancelled-已取消, completed-已完成
    private String createTime;//预约时间

    public SpaceReservation(int spaceId, int userId, String startTime, String endTime, String reservationStatus) {
        this.spaceId = spaceId;
        this.userId = userId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.reservationStatus = reservationStatus;
    }
}
