package com.itheima.mapper;

import com.itheima.pojo.StudentExpr;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface StudentExprMapper {
    // 根据学生ID查询所有经历
    List<StudentExpr> listByStudentId(@Param("studentId") Integer studentId);

    // 单条新增经历
    void insert(StudentExpr expr);

    // 批量新增多条经历
    void batchInsert(@Param("exprList") List<StudentExpr> exprList);

    // 根据学生ID删除全部经历
    void deleteByStudentId(@Param("studentId") Integer studentId);
}