/*package com.itheima.mapper;

import com.itheima.pojo.TeacherLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TeacherLogMapper {
    @Insert("insert into teacher_log (operate_time, info) values (#{operateTime}, #{info})")
    void insert(TeacherLog teacherLog);
}
 */


package com.itheima.mapper;

import com.itheima.pojo.TeacherLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import com.itheima.pojo.vo.LogStatVO;
import java.util.List;

@Mapper
public interface TeacherLogMapper {

    // 新增操作日志
    @Insert("insert into teacher_log(operate_type, operate_user, operate_time, detail) " +
            "values(#{operateType}, #{operateUser}, #{operateTime}, #{detail})")
    void insert(TeacherLog teacherLog);

    // 统计1：按日期分组，每日操作次数（日志统计页面折线图）
    @Select("SELECT DATE(operate_time) date, COUNT(id) count FROM teacher_log GROUP BY DATE(operate_time) ORDER BY date")
    List<LogStatVO.DateCount> countByDay();

    // 统计2：按操作人分组，各账号总操作次数（柱状图）
    @Select("SELECT operate_user username, COUNT(id) count FROM teacher_log GROUP BY operate_user")
    List<LogStatVO.UserCount> countByUser();
}