package com.itheima.controller;

import com.itheima.pojo.College;
import com.itheima.pojo.Result;
import com.itheima.service.CollegeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/colleges")
public class CollegeController {

    @Autowired
    private CollegeService collegeService;

    /**
     * 查询所有学院（下拉框使用）
     */
    @GetMapping
    public Result<List<College>> list() {
        log.info("查询全部学院数据");
        List<College> collegeList = collegeService.findAll();
        return Result.success(collegeList);
    }

    /**
     * 条件分页查询学院（页面表格分页）
     */
    @GetMapping("/page")
    public Result<List<College>> page(String name){
        List<College> list = collegeService.pageList(name);
        return Result.success(list);
    }

    /**
     * 根据ID查询学院（编辑回显）
     */
    @GetMapping("/{id}")
    public Result<College> getInfo(@PathVariable Integer id) {
        log.info("根据id查询学院:{}", id);
        College college = collegeService.getById(id);
        return Result.success(college);
    }

    /**
     * 新增学院
     */
    @PostMapping
    public Result add(@RequestBody College college) {
        log.info("新增学院:{}", college);
        collegeService.add(college);
        return Result.success();
    }

    /**
     * 修改学院
     */
    @PutMapping
    public Result update(@RequestBody College college) {
        log.info("修改学院:{}", college);
        collegeService.update(college);
        return Result.success();
    }

    /**
     * 删除学院
     */
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        log.info("删除学院id:{}", id);
        collegeService.deleteById(id);
        return Result.success();
    }
}