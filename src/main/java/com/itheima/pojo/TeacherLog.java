package com.itheima.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TeacherLog {
    private Integer id;
    private String operateType; //操作类型：新增/修改/删除
    private String operateUser; //操作人
    private LocalDateTime operateTime; //操作时间
    private String detail; //操作详情
}