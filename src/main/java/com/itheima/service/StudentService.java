package com.itheima.service;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import java.util.List;

public interface StudentService {
    // 分页查询
    PageResult<Student> page(Integer page, Integer pageSize, String name, Integer degree, Integer clazzId);
    // 新增学生
    void add(Student student);
    // 班级人数统计
    List<ClazzCountOption> getStudentCountData();
    // 根据id查询
    Student getById(Integer id);
    // 修改学生
    void update(Student student);
    // 批量删除
    void deleteByIds(List<Integer> ids);
    // 查询全部学生下拉
    List<Student> findAll();
}