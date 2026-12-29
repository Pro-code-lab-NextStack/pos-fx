package com.pcl.pos.dto.response;

import java.util.Date;

public class ResponseCategoryDto {
    private String id;
    private String name;
    private String description;
    private Date date;
    private int code;
    private String message;

    public ResponseCategoryDto() {
    }

    public ResponseCategoryDto(String id, String name, String description, Date date, int code, String message) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.code = code;
        this.message = message;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
