package com.itheima.pojo.vo;
import lombok.Data;
import java.util.List;

@Data
public class TeacherStatVO {
    // 学院分组数据
    private List<NameCount> collegeList;
    // 性别分组数据
    private List<NameCount> genderList;
    // 职位分组数据
    private List<NameCount> jobList;

    @Data
    public static class NameCount {
        private String name;
        private Integer count;
    }
}