package com.zilla.wallet_ledger.core.commons.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Standard REST envelope matching the bnpl-service API response format.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private String message;
    private T data;
    private String errorCode;

    public ApiResponse(final String message, final T data) {
        this.message = message;
        this.data = data;
    }

    public static <T> ApiResponse<T> ok(final String message, final T data) {
        return new ApiResponse<>(message, data);
    }
}
