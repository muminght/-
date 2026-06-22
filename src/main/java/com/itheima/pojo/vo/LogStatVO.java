package com.itheima.pojo.vo;
import lombok.Data;
import java.util.List;

@Data
public class LogStatVO {
    private List<DateCount> dayList;
    private List<UserCount> userList;

    @Data
    public static class DateCount{
        private String date;
        private Integer count;
    }
    @Data
    public static class UserCount{
        private String username;
        private Integer count;
    }
}