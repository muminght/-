package com.itheima.service.impl;

import com.itheima.mapper.StudentExprMapper;
import com.itheima.pojo.StudentExpr;
import com.itheima.service.StudentExprService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentExprServiceImpl implements StudentExprService {

    @Autowired
    private StudentExprMapper studentExprMapper;

    @Override
    public void insertBatch(List<StudentExpr> exprList) {
        studentExprMapper.batchInsert(exprList);
    }

    @Override
    public void deleteByStuIds(List<Integer> stuIds) {
        // 循环调用单条删除方法
        for (Integer sid : stuIds) {
            studentExprMapper.deleteByStudentId(sid);
        }
    }
}