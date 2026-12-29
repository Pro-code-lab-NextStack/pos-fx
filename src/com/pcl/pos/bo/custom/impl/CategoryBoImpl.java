package com.pcl.pos.bo.custom.impl;

import com.pcl.pos.bo.custom.CategoryBo;
import com.pcl.pos.dao.custom.CategoryDao;
import com.pcl.pos.dao.custom.impl.CategoryDaoImpl;
import com.pcl.pos.dto.request.CategoryRequestDto;
import com.pcl.pos.dto.response.ResponseCategoryDto;
import com.pcl.pos.entity.Category;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CategoryBoImpl implements CategoryBo {
    CategoryDao dao=new CategoryDaoImpl();
    @Override
    public boolean save(CategoryRequestDto dto) throws SQLException, ClassNotFoundException {
      return dao.save(
               new Category(
                       UUID.randomUUID().toString(),
                       dto.getName(),
                       dto.getDescription(),
                       Timestamp.valueOf(LocalDateTime.now())
               )
       );

    }

    @Override
    public boolean update(CategoryRequestDto dto,String id) throws SQLException, ClassNotFoundException {
       return dao.update(
                new Category(
                        id,
                        dto.getName(),
                        dto.getDescription(),
                        dto.getCreatedDate()
                )
        );
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
       return dao.delete(id);
    }

    @Override
    public List<ResponseCategoryDto> findAll() throws SQLException, ClassNotFoundException {
        List<Category> catList=dao.findAll();
        List <ResponseCategoryDto> dtoList=new ArrayList<>();
        for (Category c:catList){
            dtoList.add(new ResponseCategoryDto(
               c.getId(),
               c.getName(),
               c.getDescription(),
               c.getCreatedDate(),
               200,
               "success"
            ));
        }
        return dtoList;
    }

    @Override
    public ResponseCategoryDto findById(String id) throws SQLException, ClassNotFoundException {
        Category selectedCat =dao.findById(id);
        if (selectedCat!=null){
          return   new ResponseCategoryDto(
                    selectedCat.getId(),
                    selectedCat.getName(),
                    selectedCat.getDescription(),
                    selectedCat.getCreatedDate(),
                    200,
                    "success"
            );
        }
        return new ResponseCategoryDto(null,
                null,
                null,
                null,
                404,
                "Not Found");
    }

    @Override
    public ResponseCategoryDto findByName(String name) throws SQLException, ClassNotFoundException {
    Category selectedCat =dao.findCategoryByName(name);
    if (selectedCat!=null){
      return   new ResponseCategoryDto(
                selectedCat.getId(),
                selectedCat.getName(),
                selectedCat.getDescription(),
                selectedCat.getCreatedDate(),
                200,
                "success"
        );
    }
        return new ResponseCategoryDto(null,
                null,
                null,
                null,
                404,
                "Not Found");
    }
}
