package com.shangting.lease.common.interceptor;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.shangting.lease.common.Result;
import com.shangting.lease.common.ResultCode;
import com.shangting.lease.common.util.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.HandlerInterceptor;

import java.nio.charset.StandardCharsets;

public class AuthInterceptor implements HandlerInterceptor {

    public static final String ATTR_USER_ID = "loginUserId";
    public static final String ATTR_USER_TYPE = "loginUserType";

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private final JwtUtil jwtUtil;
    private final String expectedUserType;

    public AuthInterceptor(JwtUtil jwtUtil, String expectedUserType) {
        this.jwtUtil = jwtUtil;
        this.expectedUserType = expectedUserType;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        String token = request.getHeader("Authorization");
        if (token == null || token.isBlank()) {
            token = request.getHeader("token");
        }
        if (token == null || token.isBlank()) {
            token = request.getParameter("token");
        }
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        if (token == null || token.isBlank()) {
            return reject(response);
        }
        try {
            Claims claims = jwtUtil.parse(token);
            String userType = claims.get("userType", String.class);
            if (expectedUserType != null && !expectedUserType.equals(userType)) {
                return reject(response);
            }
            request.setAttribute(ATTR_USER_ID, Long.valueOf(claims.getSubject()));
            request.setAttribute(ATTR_USER_TYPE, userType);
            request.setAttribute("loginUsername", claims.get("username", String.class));
            return true;
        } catch (Exception e) {
            return reject(response);
        }
    }

    private boolean reject(HttpServletResponse response) throws Exception {
        response.setStatus(HttpServletResponse.SC_OK);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        Result<Void> body = Result.fail(ResultCode.UNAUTHORIZED.getCode(), ResultCode.UNAUTHORIZED.getMessage());
        response.getWriter().write(MAPPER.writeValueAsString(body));
        return false;
    }
}
