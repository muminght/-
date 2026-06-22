package com.itheima.service.impl;

import com.itheima.mapper.TeacherMapper;
import com.itheima.pojo.PageResult;
import com.itheima.pojo.Teacher;
import com.itheima.pojo.TeacherQueryParam;
import com.itheima.service.TeacherService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherMapper teacherMapper;

    @Override
    public PageResult<Teacher> page(TeacherQueryParam param) {
        PageHelper.startPage(param.getPage(), param.getPageSize());
        Page<Teacher> page = (Page<Teacher>) teacherMapper.list(param);
        return new PageResult<>(page.getTotal(), page.getResult());
    }

    @Override
    public List<Teacher> findAll() {
        return teacherMapper.findAll();
    }

    @Override
    public void add(Teacher teacher) {
        teacher.setCreateTime(LocalDateTime.now());
        teacher.setUpdateTime(LocalDateTime.now());
        // 默认密码
        if(teacher.getPassword() == null){
            teacher.setPassword("123456");
        }
        teacherMapper.insert(teacher);
    }

    //记录日志
        /*TeacherLog log = new TeacherLog();
        log.setOperateTime(LocalDateTime.now());
        log.setInfo("新增教师：" + teacher.getName());
        teacherLogMapper.insert(log);

         */

@Override
public void deleteByIds(List<Integer> ids) {
    teacherMapper.deleteByIds(ids);
}

@Override
public Teacher getInfo(Integer id) {
    return teacherMapper.getInfo(id);
}

@Override
public Teacher getById(Integer id) {
    return teacherMapper.getById(id);
}

@Override
public void updateById(Teacher teacher) {
    teacher.setUpdateTime(LocalDateTime.now());
    teacherMapper.updateById(teacher);
}

@Override
public List<Map<String, Object>> countTeacherJobData() {
    return teacherMapper.countTeacherJobData();
}

@Override
public List<Map> countTeacherGenderData() {
    return teacherMapper.countTeacherGenderData();
}
}