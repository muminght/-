package com.itheima.pojo;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class Teacher {
    private Integer id;
    private String username;
    private String password;
    private String name;
    private Integer gender;
    private String phone;
    private Integer job;
    private Integer salary;
    private String image;
    private LocalDate entryDate;
    private Integer collegeId;
    private String collegeName; // 关联查询学院名称
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}