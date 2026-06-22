package com.itheima.mapper;

import com.itheima.pojo.Clazz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface ClazzMapper {

    /**
     * 添加班级信息
     */
    void insert(Clazz clazz);

    /**
     * 动态条件分页查询班级列表（表格）
     */
    List<Clazz> list(
            @Param("name") String name,
            @Param("begin") LocalDate begin,
            @Param("end") LocalDate end);

    /**
     * 查询全部班级（下拉框）
     */
    List<Clazz> findAll();

    /**
     * 根据id查询班级（编辑回显）
     */
    Clazz getById(@Param("id") Integer id);

    /**
     * 修改班级
     */
    void update(Clazz clazz);

    /**
     * 根据id删除班级
     */
    void deleteById(@Param("id") Integer id);
}