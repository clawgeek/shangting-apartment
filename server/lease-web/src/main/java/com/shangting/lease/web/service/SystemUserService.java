package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.common.exception.LeaseException;
import com.shangting.lease.common.util.JwtUtil;
import com.shangting.lease.common.util.PasswordUtil;
import com.shangting.lease.model.entity.SystemUser;
import com.shangting.lease.model.enums.BaseStatus;
import com.shangting.lease.model.vo.LoginVo;
import com.shangting.lease.web.mapper.SystemUserMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class SystemUserService extends ServiceImpl<SystemUserMapper, SystemUser> {

    private final JwtUtil jwtUtil;

    public SystemUserService(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    public LoginVo login(String username, String password) {
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new LeaseException("用户名和密码不能为空");
        }
        SystemUser user = getOne(new LambdaQueryWrapper<SystemUser>().eq(SystemUser::getUsername, username));
        if (user == null) {
            throw new LeaseException("用户名或密码错误");
        }
        if (!PasswordUtil.md5(password).equalsIgnoreCase(user.getPassword())) {
            throw new LeaseException("用户名或密码错误");
        }
        if (user.getStatus() == BaseStatus.DISABLED) {
            throw new LeaseException("账号已被禁用，请联系管理员");
        }
        LoginVo vo = new LoginVo();
        vo.setToken(jwtUtil.createToken(user.getId(), "ADMIN", user.getUsername()));
        vo.setUserInfo(user);
        return vo;
    }

    public SystemUser getByUsername(String username) {
        return getOne(new LambdaQueryWrapper<SystemUser>().eq(SystemUser::getUsername, username));
    }
}
