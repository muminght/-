package com.itheima.service.impl;

import com.itheima.mapper.TeacherLogMapper;
import com.itheima.pojo.TeacherLog;
import com.itheima.service.TeacherLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherLogServiceImpl implements TeacherLogService {
    @Autowired
    private TeacherLogMapper teacherLogMapper;

    @Override
    public void saveLog(TeacherLog teacherLog) {
        teacherLogMapper.insert(teacherLog);
    }

    @Override
    public List<TeacherLog> findAll() {
        return null;
    }
}