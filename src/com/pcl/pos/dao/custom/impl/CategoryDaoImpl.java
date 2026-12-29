package com.pcl.pos.dao.custom.impl;

import com.pcl.pos.dao.custom.CategoryDao;
import com.pcl.pos.entity.Category;

import java.sql.SQLException;
import java.util.List;

public class CategoryDaoImpl implements CategoryDao {
    @Override
    public Category findCategoryByName(String name) {
        return null;
    }

    @Override
    public boolean save(Category category) throws ClassNotFoundException, SQLException {
        return false;
    }

    @Override
    public boolean update(Category category) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String s) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public Category findById(String s) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public List<Category> findAll() throws SQLException, ClassNotFoundException {
        return List.of();
    }
}
