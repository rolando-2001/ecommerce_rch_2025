package com.rch.ecommerce.utilities.common;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.rch.ecommerce.persistence.enums.EResponseStatus;

@JsonPropertyOrder({"status", "message", "data"})
public record ApiResponse<T>(
        EResponseStatus status,
        String message,
        T data
) { }