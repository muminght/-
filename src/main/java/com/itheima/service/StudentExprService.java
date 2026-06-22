package com.itheima.service;

import com.itheima.pojo.StudentExpr;
import java.util.List;

public interface StudentExprService {
    /**
     * 批量保存读书经历
     */
    void insertBatch(List<StudentExpr> exprList);

    /**
     * 批量删除读书经历
     */
    void deleteByStuIds(List<Integer> stuIds);
}