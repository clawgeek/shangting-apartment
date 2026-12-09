package com.shangting.lease.model.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SystemUserType {

    ADMIN(0, "管理员"),
    STAFF(1, "员工");

    @EnumValue
    private final Integer code;
    private final String desc;

    SystemUserType(Integer code, String desc) {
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
    public static SystemUserType fromCode(Integer code) {
        return (code != null && code == 1) ? STAFF : ADMIN;
    }
}
