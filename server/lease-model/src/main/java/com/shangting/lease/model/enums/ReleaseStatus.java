package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ReleaseStatus {

    NOT_RELEASED(0, "未发布"),
    RELEASED(1, "已发布");

    @EnumValue
    private final Integer code;
    private final String desc;

    ReleaseStatus(Integer code, String desc) {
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
    public static ReleaseStatus fromCode(Integer code) {
        return (code != null && code == 1) ? RELEASED : NOT_RELEASED;
    }
}
