package com.pcl.pos.dao.custom.impl;

import com.pcl.pos.dao.CrudUtill;
import com.pcl.pos.dao.custom.CategoryDao;
import com.pcl.pos.entity.Category;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryDaoImpl implements CategoryDao {
    @Override
    public Category findCategoryByName(String name) throws SQLException, ClassNotFoundException {
       String sql="SELECT * FROM category WHERE name=?";
      ResultSet set= CrudUtill.execute(sql,name);
      if (set.next()){
          return new Category(
                  set.getString(1),
                  set.getString(2),
                  set.getString(3),
                  set.getDate(4)
          );
      }
      return null;
    }

    @Override
    public boolean save(Category category) throws ClassNotFoundException, SQLException {
        String sql="INSERT INTO category VALUES(?,?,?,?)";
       return CrudUtill.execute(sql,
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.getCreatedDate());

    }

    @Override
    public boolean update(Category category) throws SQLException, ClassNotFoundException {
        String sql="UPDATE category SET name=?,description=? WHERE id=?";
       return CrudUtill.execute(sql,
                category.getName(),
                category.getDescription(),
                category.getId());

    }

    @Override
    public boolean delete(String s) throws SQLException, ClassNotFoundException {
       String sql="DELETE FROM category WHERE id=?";
        return CrudUtill.execute(sql,s);
    }

    @Override
    public Category findById(String s) throws SQLException, ClassNotFoundException {
       String sql="SELECT * FROM category WHERE id=?";
        ResultSet set = CrudUtill.execute(sql, s);
       if (set.next()){
           return new Category(
                   set.getString(1),
                   set.getString(2),
                   set.getString(3),
                   set.getDate(4)
           );
       }
       return null;
    }

    @Override
    public List<Category> findAll() throws SQLException, ClassNotFoundException {
       List <Category> catList=new ArrayList<>();
       String sql="SELECT * FROM category";
       ResultSet set =CrudUtill.execute(sql);
       while (set.next()){
           catList.add(new Category(
                   set.getString(1),
                   set.getString(2),
                   set.getString(3),
                   set.getDate(4)
           ));
       }
       return catList;
    }
}
