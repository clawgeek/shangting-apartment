package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.shangting.lease.model.enums.BaseStatus;
import com.shangting.lease.model.enums.SystemUserType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "后台员工信息表")
@TableName("system_user")
public class SystemUser extends BaseEntity {

    @Schema(description = "用户名")
    @TableField("username")
    private String username;

    @JsonIgnore
    @Schema(description = "密码")
    @TableField("password")
    private String password;

    @Schema(description = "姓名")
    @TableField("name")
    private String name;

    @Schema(description = "用户类型")
    @TableField("type")
    private SystemUserType type;

    @Schema(description = "手机号码")
    @TableField("phone")
    private String phone;

    @Schema(description = "头像地址")
    @TableField("avatar_url")
    private String avatarUrl;

    @Schema(description = "备注信息")
    @TableField("additional_info")
    private String additionalInfo;

    @Schema(description = "岗位id")
    @TableField("post_id")
    private Long postId;

    @Schema(description = "账号状态")
    @TableField("status")
    private BaseStatus status;
}
