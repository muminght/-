package com.itheima.pojo;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class StudentExpr {
    private Integer id;
    private Integer studentId;      //学生编号
    private LocalDate startDate;   //入学时间
    private LocalDate endDate;     //毕业时间
    private String schoolName;     //学校名称
    private String duty;           //职务：班长/学习委员/普通学生等
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}