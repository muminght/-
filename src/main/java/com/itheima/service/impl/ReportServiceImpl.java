package com.itheima.service.impl;

import com.itheima.mapper.EmpMapper;
import com.itheima.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Override
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getEmpJobData() {

        return (List<Map<String, Object>>) (List) empMapper.countEmpJobData();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> getEmpGenderData() {

        return (List<Map<String, Object>>) (List) empMapper.countEmpGenderData();
    }
}