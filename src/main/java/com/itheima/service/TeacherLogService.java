package com.itheima.service;

import com.itheima.pojo.TeacherLog;
import java.util.List;

public interface TeacherLogService {
    //新增操作日志
    void saveLog(TeacherLog teacherLog);

    //查询全部日志
    List<TeacherLog> findAll();
}