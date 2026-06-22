package com.itheima.mapper;

import com.itheima.pojo.Teacher;
import com.itheima.pojo.TeacherQueryParam;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

/**
 * 教师Mapper
 */
@Mapper
public interface TeacherMapper {

    /**
     * 条件分页查询教师信息
     */
    List<Teacher> list(TeacherQueryParam teacherQueryParam);

    /**
     * 新增教师
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into teacher(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            " values (#{username}, #{name}, #{gender},#{phone},#{job},#{salary},#{image},#{entryDate},#{deptId},#{createTime},#{updateTime})")
    void insert(Teacher teacher);

    /**
     * 查询全部教师（修正表名emp→teacher）
     */
    @Select("select id, name from teacher")
    List<Teacher> findAll();

    /**
     * 批量删除
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 根据ID查详情（含学院名称）
     */
    Teacher getInfo(Integer id);

    /**
     * 根据ID单查
     */
    Teacher getById(Integer id);

    /**
     * 修改教师
     */
    void updateById(Teacher teacher);

    /**
     * 各职位人数统计
     */
    @MapKey("pos")
    List<Map<String,Object>> countTeacherJobData();

    /**
     * 性别数据统计
     */
    @MapKey("name")
    List<Map> countTeacherGenderData();
}