package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum LeaseSourceType {

    NEW(0, "新签"),
    RENEW(1, "续约");

    @EnumValue
    private final Integer code;
    private final String desc;

    LeaseSourceType(Integer code, String desc) {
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
    public static LeaseSourceType fromCode(Integer code) {
        return (code != null && code == 1) ? RENEW : NEW;
    }
}
