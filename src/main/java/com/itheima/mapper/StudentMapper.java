package com.itheima.mapper;

import com.itheima.pojo.ClazzCountOption;
import com.itheima.pojo.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<ClazzCountOption> countStudentByClazz();

    /**
     * 添加学生
     */
    void insert(Student student);

    /**
     * 动态条件查询
     */
    List<Student> list(
            @Param("name") String name,
            @Param("degree") Integer degree,
            @Param("clazzId") Integer clazzId
    );

    /**
     * 批量插入
     */
    void insertBatch(@Param("studentList") List<Student> studentList);

    List<Student> findAll();
    Student getById(@Param("id") Integer id);
    void update(Student student);
    void deleteByIds(@Param("ids") List<Integer> ids);
}