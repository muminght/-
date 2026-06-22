package com.itheima.service;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Teacher;
import com.itheima.pojo.TeacherQueryParam;
import java.util.List;
import java.util.Map;

public interface TeacherService {
    // 分页查询
    PageResult<Teacher> page(TeacherQueryParam param);
    // 查询全部教师（下拉）
    List<Teacher> findAll();
    // 新增
    void add(Teacher teacher);
    // 批量删除
    void deleteByIds(List<Integer> ids);
    // 根据id查详情（带学院）
    Teacher getInfo(Integer id);
    // 根据id单查
    Teacher getById(Integer id);
    // 修改
    void updateById(Teacher teacher);
    // 职位统计
    List<Map<String,Object>> countTeacherJobData();
    // 性别统计
    List<Map> countTeacherGenderData();
}