package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.pojo.StudentExpr;
import com.itheima.service.StudentExprService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/studentExprs")
public class StudentExprController {

    @Autowired
    private StudentExprService studentExprService;

    /**
     * 批量添加学生读书经历
     */
    @PostMapping
    public Result insertBatch(@RequestBody List<StudentExpr> exprList){
        log.info("批量添加学生读书经历：{}", exprList);
        studentExprService.insertBatch(exprList);
        return Result.success();
    }

    /**
     * 批量删除学生读书经历
     */
    @DeleteMapping
    public Result deleteByStuIds(@RequestBody List<Integer> stuIds){
        log.info("批量删除学生读书经历，学生id：{}", stuIds);
        studentExprService.deleteByStuIds(stuIds);
        return Result.success();
    }
}