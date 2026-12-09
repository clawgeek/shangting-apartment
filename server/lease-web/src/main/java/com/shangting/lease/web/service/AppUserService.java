package com.shangting.lease.web.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shangting.lease.common.RedisKeyConstant;
import com.shangting.lease.common.exception.LeaseException;
import com.shangting.lease.common.util.JwtUtil;
import com.shangting.lease.model.entity.UserInfo;
import com.shangting.lease.model.enums.BaseStatus;
import com.shangting.lease.model.vo.AppLoginVo;
import com.shangting.lease.web.mapper.UserInfoMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;
import java.util.regex.Pattern;

@Slf4j
@Service
public class AppUserService extends ServiceImpl<UserInfoMapper, UserInfo> {

    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    private final StringRedisTemplate redisTemplate;
    private final JwtUtil jwtUtil;

    @Value("${lease.sms.mock-code:1234}")
    private String mockCode;

    @Value("${lease.sms.mock-enabled:true}")
    private boolean mockEnabled;

    public AppUserService(StringRedisTemplate redisTemplate, JwtUtil jwtUtil) {
        this.redisTemplate = redisTemplate;
        this.jwtUtil = jwtUtil;
    }

    public String sendCode(String phone) {
        checkPhone(phone);
        String code = mockEnabled ? mockCode : String.valueOf((int) ((Math.random() * 9 + 1) * 100000));
        redisTemplate.opsForValue().set(RedisKeyConstant.APP_LOGIN_CODE + phone, code, Duration.ofMinutes(5));
        log.info("手机号 {} 的验证码为 {}（演示模式，生产环境请接入阿里云短信）", phone, code);
        return mockEnabled ? code : "验证码已发送";
    }

    public AppLoginVo login(String phone, String code) {
        checkPhone(phone);
        String cached = redisTemplate.opsForValue().get(RedisKeyConstant.APP_LOGIN_CODE + phone);
        if (cached == null || !cached.equals(code)) {
            throw new LeaseException("验证码错误或已过期");
        }
        redisTemplate.delete(RedisKeyConstant.APP_LOGIN_CODE + phone);
        UserInfo user = getOne(new LambdaQueryWrapper<UserInfo>().eq(UserInfo::getPhone, phone));
        boolean newUser = false;
        if (user == null) {
            user = new UserInfo();
            user.setPhone(phone);
            user.setPassword(UUID.randomUUID().toString());
            user.setNickname("租客" + phone.substring(7));
            user.setStatus(BaseStatus.ENABLED);
            save(user);
            newUser = true;
        }
        if (user.getStatus() == BaseStatus.DISABLED) {
            throw new LeaseException("账号已被禁用");
        }
        AppLoginVo vo = new AppLoginVo();
        vo.setToken(jwtUtil.createToken(user.getId(), "APP", phone));
        vo.setUserInfo(user);
        vo.setNewUser(newUser);
        return vo;
    }

    private void checkPhone(String phone) {
        if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
            throw new LeaseException("请输入正确的手机号码");
        }
    }
}
