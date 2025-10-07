package com.pandz.rest_client.exception;

import com.pandz.rest_client.model.internal.ApiBaseResponse;
import com.pandz.rest_client.util.ResponseUtil;

import java.io.Serializable;

public class RestException extends RuntimeException {
    private final String messageCode;
    private final String errorCode;
    private final String errorMessage;

    public RestException(String message, String code, String errorMessage) {
        super(message);
        this.messageCode = message;
        this.errorCode = code;
        this.errorMessage = errorMessage;
    }

    public ApiBaseResponse<Serializable> apiResponseBase() {
        return ResponseUtil.buildResponse(this.messageCode, this.errorCode);
    }
}
