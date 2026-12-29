package com.pcl.pos.dto.request;

import java.util.Date;

public class CategoryRequestDto {
    private String name;
    private String description;
    private Date createdDate;

    public CategoryRequestDto() {
    }

    public CategoryRequestDto(String name, String description, Date createdDate) {
        this.name = name;
        this.description = description;
        this.createdDate = createdDate;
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

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }
}
