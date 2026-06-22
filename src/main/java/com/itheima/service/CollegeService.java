package com.itheima.service;

import com.itheima.pojo.College;


import java.util.List;

public interface CollegeService {
    /**
     * 查询所有学院
     */
    List<College> findAll();

    /**
     * id查询学院
     */
    College getById(Integer id);
    /**
     * 新增学院
     */
    void add(College college);

    void update(College college);

    void deleteById(Integer id);

    /**
     * 条件模糊查询学院
     */
    List<College> pageList(String name);
}
