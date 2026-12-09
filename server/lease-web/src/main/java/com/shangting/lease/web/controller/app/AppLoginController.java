package com.shangting.lease.web.controller.app;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.UserInfo;
import com.shangting.lease.model.vo.AppLoginDto;
import com.shangting.lease.model.vo.AppLoginVo;
import com.shangting.lease.web.service.AppUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@Tag(name = "移动端-登录")
@RestController
@RequestMapping("/app")
public class AppLoginController {

    private final AppUserService appUserService;

    public AppLoginController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @Operation(summary = "发送短信验证码（演示模式直接返回验证码）")
    @PostMapping("/code")
    public Result<String> sendCode(@RequestParam String phone) {
        return Result.ok("验证码已发送", appUserService.sendCode(phone));
    }

    @Operation(summary = "手机号验证码登录")
    @PostMapping("/login")
    public Result<AppLoginVo> login(@RequestBody @Valid AppLoginDto dto) {
        return Result.ok(appUserService.login(dto.getPhone(), dto.getCode()));
    }

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/user/info")
    public Result<UserInfo> info(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("loginUserId");
        return Result.ok(appUserService.getById(userId));
    }
}
