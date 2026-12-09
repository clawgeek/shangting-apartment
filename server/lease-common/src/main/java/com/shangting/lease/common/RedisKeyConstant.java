package com.shangting.lease.common;

public final class RedisKeyConstant {

    private RedisKeyConstant() {
    }

    /** 移动端短信验证码 */
    public static final String APP_LOGIN_CODE = "lease:app:login:code:";

    /** 公寓列表缓存 */
    public static final String APP_APARTMENT_LIST = "lease:app:apartment:list";

    /** 公寓详情缓存 */
    public static final String APP_APARTMENT_DETAIL = "lease:app:apartment:detail:";
}
