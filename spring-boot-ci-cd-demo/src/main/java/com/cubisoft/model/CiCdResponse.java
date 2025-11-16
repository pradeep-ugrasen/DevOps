package com.cubisoft.model;

public class CiCdResponse {

    private String message;
    private String status;

    public CiCdResponse(String message, String status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public String getStatus() {
        return status;
    }
}
