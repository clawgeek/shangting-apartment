package com.shangting.lease.common.exception;

public class LeaseException extends RuntimeException {

    private final Integer code;

    public LeaseException(String message) {
        this(500, message);
    }

    public LeaseException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    public Integer getCode() {
        return code;
    }
}
