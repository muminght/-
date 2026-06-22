package com.itheima.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class College {
    private Integer id;
    private String name;          //学院名称
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}