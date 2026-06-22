package com.itheima.service;

import com.itheima.pojo.Emp;
import com.itheima.pojo.EmpQueryParam;
import com.itheima.pojo.LoginInfo;
import com.itheima.pojo.PageResult;
import java.util.List;

public interface EmpService {

    /**
     * 登录
     */
    LoginInfo login(Emp emp);

    /**
     * 分页查询
     */
    PageResult<Emp> page(EmpQueryParam empQueryParam);

    /**
     * 新增员工
     */
    void save(Emp emp) throws Exception;

    /**
     * 查询所有的员工数据
     */
    List<Emp> list();

    /**
     * 批量删除员工
     */
    void deleteByIds(List<Integer> ids);

    /**
     * 更新员工信息
     */
    void update(Emp emp);
}