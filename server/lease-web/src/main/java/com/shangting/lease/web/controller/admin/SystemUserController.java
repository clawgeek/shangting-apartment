package com.shangting.lease.web.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shangting.lease.common.Result;
import com.shangting.lease.common.exception.LeaseException;
import com.shangting.lease.common.util.PasswordUtil;
import com.shangting.lease.model.entity.SystemUser;
import com.shangting.lease.model.enums.BaseStatus;
import com.shangting.lease.web.service.SystemUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@Tag(name = "后台管理-员工管理")
@RestController
@RequestMapping("/admin/system/user")
public class SystemUserController {

    private final SystemUserService systemUserService;

    public SystemUserController(SystemUserService systemUserService) {
        this.systemUserService = systemUserService;
    }

    @Operation(summary = "分页查询员工")
    @GetMapping("/page")
    public Result<Page<SystemUser>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                         @RequestParam(required = false) String name,
                                         @RequestParam(required = false) BaseStatus status) {
        return Result.ok(systemUserService.page(new Page<>(pageNum, pageSize),
                new LambdaQueryWrapper<SystemUser>()
                        .like(StringUtils.hasText(name), SystemUser::getName, name)
                        .eq(status != null, SystemUser::getStatus, status)
                        .orderByDesc(SystemUser::getId)));
    }

    @Operation(summary = "保存或更新员工")
    @PostMapping("/saveOrUpdate")
    public Result<Void> saveOrUpdate(@RequestBody SystemUser user) {
        if (!StringUtils.hasText(user.getUsername())) {
            throw new LeaseException("用户名不能为空");
        }
        Long count = systemUserService.count(new LambdaQueryWrapper<SystemUser>()
                .eq(SystemUser::getUsername, user.getUsername())
                .ne(user.getId() != null, SystemUser::getId, user.getId()));
        if (count > 0) {
            throw new LeaseException("用户名已存在");
        }
        String password = user.getPassword();
        if (StringUtils.hasText(password)) {
            user.setPassword(PasswordUtil.md5(password));
        } else if (user.getId() == null) {
            user.setPassword(PasswordUtil.md5("123456"));
        } else {
            user.setPassword(null);
        }
        if (user.getStatus() == null) {
            user.setStatus(BaseStatus.ENABLED);
        }
        systemUserService.saveOrUpdate(user);
        return Result.ok();
    }

    @Operation(summary = "修改员工状态")
    @PutMapping("/status/{id}/{status}")
    public Result<Void> updateStatus(@PathVariable Long id, @PathVariable Integer status) {
        SystemUser user = new SystemUser();
        user.setId(id);
        user.setStatus(BaseStatus.fromCode(status));
        systemUserService.updateById(user);
        return Result.ok();
    }

    @Operation(summary = "删除员工")
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        systemUserService.removeById(id);
        return Result.ok();
    }
}
