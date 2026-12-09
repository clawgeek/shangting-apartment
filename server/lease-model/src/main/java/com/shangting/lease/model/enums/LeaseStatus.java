package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum LeaseStatus {

    WAIT_SIGN(0, "待签约"),
    SIGNED(1, "已签约"),
    CHECKOUT(2, "已退租"),
    EXPIRED(3, "已到期");

    @EnumValue
    private final Integer code;
    private final String desc;

    LeaseStatus(Integer code, String desc) {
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
    public static LeaseStatus fromCode(Integer code) {
        if (code == null) {
            return WAIT_SIGN;
        }
        for (LeaseStatus value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return WAIT_SIGN;
    }
}
