package com.itheima.controller;

import com.itheima.mapper.TeacherLogMapper;
import com.itheima.pojo.Result;
import com.itheima.pojo.vo.LogStatVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/log")
public class LogController {

    @Autowired
    private TeacherLogMapper teacherLogMapper;

    // 日志统计接口 前端访问 GET /log/stat
    @GetMapping("/stat")
    public Result<LogStatVO> logStat(){
        LogStatVO vo = new LogStatVO();
        vo.setDayList(teacherLogMapper.countByDay());
        vo.setUserList(teacherLogMapper.countByUser());
        return Result.success(vo);
    }
}