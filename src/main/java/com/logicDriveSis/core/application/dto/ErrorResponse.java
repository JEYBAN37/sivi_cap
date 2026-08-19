package com.logicDriveSis.core.application.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder(toBuilder = true)
public class ErrorResponse {
    private List<ErrorDetail> errors;
}
