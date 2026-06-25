package com.ssm.work1.service;

import com.ssm.work1.pojo.User;

import java.util.List;

// 只定义功能，不写实现代码
public interface UserService {
    // 查询全部用户
    List<User> selectAll();
    // 根据id查单个
    User selectByid(int id);
    // 根据姓名查询
    List<User> selectUserByName(String username);
    // 新增用户
    Integer insertUser(User user);
    // 修改用户
    Integer updateUser(User user);
    // 删除用户
    Integer deleteUser(Integer userId);
}
