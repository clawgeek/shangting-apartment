package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.SystemUser;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "后台登录结果")
public class LoginVo {

    @Schema(description = "登录令牌")
    private String token;

    @Schema(description = "登录用户信息")
    private SystemUser userInfo;
}
