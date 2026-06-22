package com.itheima.pojo.vo;
import lombok.Data;
import java.util.List;

@Data
public class StudentStatVO {
    // 班级人数
    private List<NameCount> clazzList;
    // 学历分布
    private List<NameCount> degreeList;
    // 违纪扣分区间
    private List<RangeCount> violationList;

    @Data
    public static class NameCount {
        private String name;
        private Integer count;
    }

    @Data
    public static class RangeCount {
        private String range;
        private Integer count;
    }
}