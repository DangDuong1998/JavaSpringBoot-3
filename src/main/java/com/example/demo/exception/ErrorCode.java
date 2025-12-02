package com.example.demo.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
@AllArgsConstructor
@Getter
public enum ErrorCode {

    USER_EXISTED(1002,"User existed"),
    USER_NOT_EXISTED(1005,"User not existed"),
    INVALID_KEY(1001,"Invalid message key"),
    USERNAME_INVALID(1003,"Username must be at least 3 characters"),
    INVALID_PASSWORD(1004,"Password must be at least 8 characters"),
    UNCATEGORIZED_EXCEPTION(9999,"Uncategorized error"),
    UNAUTHENTICATED(1404,"Unauthenticated");

    private int code;
    private String message;


}
