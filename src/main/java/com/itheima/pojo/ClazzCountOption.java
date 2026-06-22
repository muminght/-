package com.itheima.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClazzCountOption {
    private List<Object> clazzName;  //班级名称集合
    private List<Object> countData;  //对应人数集合
}