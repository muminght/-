package com.itheima.controller;

import com.itheima.pojo.PageResult;
import com.itheima.pojo.Result;
import com.itheima.pojo.Teacher;
import com.itheima.pojo.TeacherQueryParam;
import com.itheima.service.TeacherService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;


    // 分页查询教师列表
    @GetMapping
    public Result<PageResult<Teacher>> page(TeacherQueryParam param){
        log.info("教师分页查询参数：{}", param);
        PageResult<Teacher> pageResult = teacherService.page(param);
        return Result.success(pageResult);
    }
    // 查询全部教师（班级下拉使用 /api/teachers/all）
    @GetMapping("/all")
    public Result<List<Teacher>> listAll(){
        List<Teacher> list = teacherService.findAll();
        return Result.success(list);
    }

    // 新增教师
    @PostMapping
    public Result add(@RequestBody Teacher teacher){
        log.info("新增教师：{}", teacher);
        teacherService.add(teacher);
        return Result.success();
    }


    // 批量删除
    @DeleteMapping
    public Result delete(@RequestBody List<Integer> ids){
        log.info("批量删除教师id：{}", ids);
        teacherService.deleteByIds(ids);
        return Result.success();
    }

        /**
         * 批量删除员工
         */
        //方式一：在Controller方法中通过数组来接收
        //多个参数，默认可以将其封装到一个数组中，需要保证前端传递的参数名 与 方法形参名称保持一致。
        //@DeleteMapping
       // public Result delete(Integer[] ids){
      //      log.info("批量删除部门: ids={} ", Arrays.asList(ids));
     //       return Result.success();
    //    }
        //方式二：在Controller方法中通过集合来接收(推荐)
        //也可以将其封装到一个List<Integer> 集合中，如果要将其封装到一个集合中，需要在集合前面加上 @RequestParam 注解。
    /*@DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        log.info("批量删除部门: ids={} ", ids);
        teacherService.deleteByIds(ids);
        return Result.success();
    }
     */

// 根据ID查询详情（编辑回显）
        @GetMapping("/{id}")
        public Result<Teacher> getInfo(@PathVariable Integer id){
            Teacher teacher = teacherService.getInfo(id);
            return Result.success(teacher);
        }

    // 修改教师
    @PutMapping
    public Result update(@RequestBody Teacher teacher){
        log.info("修改教师：{}", teacher);
        teacherService.updateById(teacher);
        return Result.success();
    }

    // 职位统计图表
    @GetMapping("/stat/job")
    public Result<List<Map<String,Object>>> statJob(){
        return Result.success(teacherService.countTeacherJobData());
    }

    // 性别统计图表
    @GetMapping("/stat/gender")
    public Result<List<Map>> statGender(){
        return Result.success(teacherService.countTeacherGenderData());
    }
}

