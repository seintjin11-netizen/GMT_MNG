package com.gcp.iot.web.cc.exception;

import lombok.Getter;

@Getter
public class EyesBoxException extends RuntimeException {

    private final ErrorCode errorCode;
    private final String message;

    public EyesBoxException(ErrorCode errorCode) {
        this(errorCode, errorCode.getMessage());
    }

    public EyesBoxException(ErrorCode errorCode, String message) {
        this.errorCode = errorCode;
        this.message = message;
    }
}
