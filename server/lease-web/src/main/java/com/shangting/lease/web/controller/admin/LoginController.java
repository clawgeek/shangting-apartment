package com.shangting.lease.web.controller.admin;

import com.shangting.lease.common.Result;
import com.shangting.lease.model.entity.SystemUser;
import com.shangting.lease.model.vo.LoginDto;
import com.shangting.lease.model.vo.LoginVo;
import com.shangting.lease.web.service.SystemUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "后台管理-登录")
@RestController
@RequestMapping("/admin")
public class LoginController {

    private final SystemUserService systemUserService;

    public LoginController(SystemUserService systemUserService) {
        this.systemUserService = systemUserService;
    }

    @Operation(summary = "登录")
    @PostMapping("/login")
    public Result<LoginVo> login(@RequestBody @Valid LoginDto dto) {
        return Result.ok(systemUserService.login(dto.getUsername(), dto.getPassword()));
    }

    @Operation(summary = "获取当前登录用户")
    @GetMapping("/info")
    public Result<SystemUser> info(HttpServletRequest request) {
        Long userId = (Long) request.getAttribute("loginUserId");
        return Result.ok(systemUserService.getById(userId));
    }

    @Operation(summary = "退出登录")
    @PostMapping("/logout")
    public Result<Void> logout() {
        return Result.ok("已退出登录", null);
    }
}
