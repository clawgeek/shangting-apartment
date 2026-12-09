package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum BaseStatus {

    DISABLED(0, "禁用"),
    ENABLED(1, "正常");

    @EnumValue
    private final Integer code;
    private final String desc;

    BaseStatus(Integer code, String desc) {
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
    public static BaseStatus fromCode(Integer code) {
        if (code == null) {
            return ENABLED;
        }
        for (BaseStatus value : values()) {
            if (value.code.equals(code)) {
                return value;
            }
        }
        return ENABLED;
    }
}
