package com.itheima.mapper;

import com.itheima.pojo.College;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface CollegeMapper {
    List<College> findAll();
    List<College> pageList(@Param("name") String name);


   // @Select("select * from college where id = #{id}")
    College getById(Integer id);

    void insert(College college);
    void update(College college);
    void deleteById(Integer id);
}