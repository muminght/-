package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;

import java.time.LocalDateTime;
import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Student;
import com.itheima.service.StudentService;
import com.itheima.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentMapper studentMapper;


    /**
     * 分页条件查询学生
     */
    @Override
    public PageResult<Student> page(Integer page, Integer pageSize, String name, Integer degree, Integer clazzId) {
        // 开启分页
        PageHelper.startPage(page, pageSize);
        // 直接传三个参数，和StudentMapper.list方法匹配
        Page<Student> pageData = (Page<Student>) studentMapper.list(name, degree, clazzId);
        return new PageResult<>(pageData.getTotal(), pageData.getResult());
    }
    /**
     * 新增学生
     */
    @Override
    public void add(Student student) {
        LocalDateTime now = LocalDateTime.now();
        student.setCreateTime(now);
        student.setUpdateTime(now);
        // 默认违纪数据
        student.setViolationCount(0);
        student.setViolationScore(0);
        studentMapper.insert(student);
    }

    /**
     * 统计每个班级学生数量（数据统计图表）
     */
    @Override
    public List<ClazzCountOption> getStudentCountData() {
        return studentMapper.countStudentByClazz();
    }

    // 补充常用接口实现（编辑、删除、回显）
    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }

    @Override
    public void deleteByIds(List<Integer> ids) {
        studentMapper.deleteByIds(ids);
    }

    @Override
    public List<Student> findAll() {
        return studentMapper.findAll();
    }
}