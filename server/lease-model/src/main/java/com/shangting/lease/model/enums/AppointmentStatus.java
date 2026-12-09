package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AppointmentStatus {

    WAITING(0, "待处理"),
    CONFIRMED(1, "已确认"),
    CANCELED(2, "已取消"),
    FINISHED(3, "已完成");

    @EnumValue
    private final Integer code;
    private final String desc;

    AppointmentStatus(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    @JsonValue
    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    @JsonCreator
    public static AppointmentStatus fromCode(Integer code) {
        if (code == null) {
            return WAITING;
        }
        for (AppointmentStatus value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return WAITING;
    }
}
