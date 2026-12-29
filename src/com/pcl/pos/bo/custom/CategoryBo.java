package com.pcl.pos.bo.custom;

import com.pcl.pos.bo.SuperBo;
import com.pcl.pos.dto.request.CategoryRequestDto;
import com.pcl.pos.dto.response.ResponseCategoryDto;

import java.sql.SQLException;
import java.util.List;

public interface CategoryBo extends SuperBo {
    public boolean save(CategoryRequestDto dto) throws SQLException, ClassNotFoundException;
    public boolean update(CategoryRequestDto dto,String id) throws SQLException, ClassNotFoundException;
    public boolean delete(String id) throws SQLException, ClassNotFoundException;
    public List<ResponseCategoryDto> findAll() throws SQLException, ClassNotFoundException;
    public ResponseCategoryDto findById(String id) throws SQLException, ClassNotFoundException;
    public ResponseCategoryDto findByName(String name) throws SQLException, ClassNotFoundException;
}
