package com.pcl.pos.dao.custom;

import com.pcl.pos.dao.CrudDao;
import com.pcl.pos.entity.Category;

public interface CategoryDao extends CrudDao<Category,String> {
    public Category findCategoryByName(String name);
}
