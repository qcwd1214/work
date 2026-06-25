package com.ssm.work1.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ssm.work1.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    // 方案1：加表别名
    @Select("select * from t_user user where user.name=#{name}")
// 方案2：直接用字段名（无别名）
// @Select("select * from t_user where name=#{name}")
    List<User> selectUserByname(String name);
}
