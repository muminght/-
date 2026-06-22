package com.itheima.pojo;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TeacherQueryParam {
    private Integer page = 1;
    private Integer pageSize = 10;

    private String name;        // 姓名
    private Integer gender;     // 性别
    private Integer job;        // 职位
    private Integer deptId;     // 学院ID
    private LocalDate beginDate;// 入职开始时间
    private LocalDate endDate;  // 入职结束时间
}