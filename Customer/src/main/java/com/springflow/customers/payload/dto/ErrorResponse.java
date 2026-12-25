package com.springflow.customers.payload.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.Map;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({ "errorCode", "errorMessage", "schemaPath", "timestamp", "traceId", "validationMessage" })
public class ErrorResponse {

    @JsonProperty("schemaPath")
    private String schemaPath;

    @JsonProperty("errorCode")
    private int errorCode;

    @JsonProperty("errorMessage")
    private String errorMessage;

    @JsonProperty("validationMessage")
    private Map<String, ?> validationMessage;

    @JsonProperty("traceId")
    private String traceId;

    @JsonProperty("timestamp")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "MM/dd/yyyy hh:mm:ss a", timezone = "Asia/Kolkata")
    private Date timestamp = new Date();

    public ErrorResponse(String schemaPath, int errorCode, String errorMessage, String traceId, Map<String, ?> validationMessage) {
        this.errorMessage = errorMessage;
        this.validationMessage = validationMessage;
        this.schemaPath = schemaPath;
        this.errorCode = errorCode;
        this.traceId = traceId;
    }

    public ErrorResponse(String schemaPath, int errorCode, String errorMessage, String traceId) {
        this.schemaPath = schemaPath;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.traceId = traceId;
    }

    public ErrorResponse(String schemaPath, int errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.timestamp = timestamp;
        this.schemaPath = schemaPath;
    }
}
