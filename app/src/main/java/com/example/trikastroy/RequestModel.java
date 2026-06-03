package com.example.trikastroy;

public class RequestModel {

    int id;

    String requestType;
    String requestText;
    String status;
    String createdAt;
    String objectName;
    String fullname;

    public RequestModel(
            int id,
            String requestType,
            String requestText,
            String status,
            String createdAt,
            String objectName,
            String fullname){

        this.id = id;
        this.requestType = requestType;
        this.requestText = requestText;
        this.status = status;
        this.createdAt = createdAt;
        this.objectName = objectName;
        this.fullname = fullname;
    }
}