package com.shangting.lease.model.vo;

import com.shangting.lease.model.entity.UserInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "移动端登录结果")
public class AppLoginVo {

    private String token;

    private UserInfo userInfo;

    private boolean newUser;
}
