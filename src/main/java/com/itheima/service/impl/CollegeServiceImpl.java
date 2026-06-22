package com.itheima.service.impl;

import com.itheima.mapper.CollegeMapper;
import com.itheima.pojo.College;
import com.itheima.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CollegeServiceImpl implements CollegeService {

    @Autowired
    private CollegeMapper collegeMapper;

    @Override
    public List<College> findAll() {
        return collegeMapper.findAll();
    }

    @Override
    public College getById(Integer id) {
        return collegeMapper.getById(id);
    }

    @Override
    public void add(College college) {
        LocalDateTime now = LocalDateTime.now();
        college.setCreateTime(now);
        college.setUpdateTime(now);
        collegeMapper.insert(college);
    }

    @Override
    public void update(College college) {
        college.setUpdateTime(LocalDateTime.now());
        collegeMapper.update(college);
    }

    @Override
    public void deleteById(Integer id) {
        collegeMapper.deleteById(id);
    }

    @Override
    public List<College> pageList(String name) {
        return collegeMapper.pageList(name);
    }
}