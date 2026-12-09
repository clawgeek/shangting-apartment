package com.shangting.lease.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.shangting.lease.model.enums.BaseStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Schema(description = "移动端用户信息表")
@TableName("user_info")
public class UserInfo extends BaseEntity {

    @Schema(description = "手机号码")
    @TableField("phone")
    private String phone;

    @JsonIgnore
    @Schema(description = "密码")
    @TableField("password")
    private String password;

    @Schema(description = "头像地址")
    @TableField("avatar_url")
    private String avatarUrl;

    @Schema(description = "昵称")
    @TableField("nickname")
    private String nickname;

    @Schema(description = "账号状态")
    @TableField("status")
    private BaseStatus status;
}
