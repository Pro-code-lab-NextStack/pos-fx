package com.pcl.pos.bo.custom;

import com.pcl.pos.bo.SuperBo;
import com.pcl.pos.dto.request.CategoryRequestDto;
import com.pcl.pos.dto.response.ResponseCategoryDto;

import java.util.List;

public interface CategoryBo extends SuperBo {
    public boolean save(CategoryRequestDto dto);
    public boolean update(CategoryRequestDto dto);
    public boolean delete(String id);
    public List<ResponseCategoryDto> findAll();
    public ResponseCategoryDto findById(String id);
    public ResponseCategoryDto findByName(String name);
}
