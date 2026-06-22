package com.itheima.service;

import com.itheima.pojo.Clazz;
import com.itheima.pojo.PageResult;
import java.time.LocalDate;
import java.util.List;

public interface ClazzService {
    /**
     * 添加班级信息
     * @param clazz
     */
    void add(Clazz clazz);

    /**
     * 条件分页查询
     * @param name
     * @param begin
     * @param end
     * @param page
     * @param pageSize
     * @return
     */
    PageResult page(String name, LocalDate begin, LocalDate end, Integer page, Integer pageSize);
    /**
     * 查询全部班级
     * @return
     */
    List<Clazz> findAll();

    Clazz getById(Integer id);
    void update(Clazz clazz);
    void deleteById(Integer id);
}
