package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ItemType {

    APARTMENT(0, "公寓"),
    ROOM(1, "房间");

    @EnumValue
    private final Integer code;
    private final String desc;

    ItemType(Integer code, String desc) {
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
    public static ItemType fromCode(Integer code) {
        return (code != null && code == 1) ? ROOM : APARTMENT;
    }
}
