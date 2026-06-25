package com.ssm.work1.service.impl;

import com.ssm.work1.mapper.UserMapper;
import com.ssm.work1.pojo.User;
import com.ssm.work1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service("userServiceImpl")
public class UserServiceImpl implements UserService {
    // 自动注入mapper对象，才能调用数据库方法
    @Autowired
    private UserMapper userMapper;

    // 查询全部，调用mybatis-plus自带方法，null代表无条件查所有
    @Override
    public List<User> selectAll() {
        return userMapper.selectList(null);
    }

    // 根据id查询
    @Override
    public User selectByid(int id) {
        User user = userMapper.selectById(id);
        System.out.println(user);
        return user;
    }

    // 根据姓名查询，调用mapper自定义方法
    @Override
    public List<User> selectUserByName(String username) {
        return userMapper.selectUserByname(username);
    }

    // 新增，返回影响行数
    @Override
    public Integer insertUser(User user) {
        return userMapper.insert(user);
    }

    // 修改
    @Override
    public Integer updateUser(User user) {
        return userMapper.updateById(user);
    }

    // 删除
    @Override
    public Integer deleteUser(Integer userId) {
        return userMapper.deleteById(userId);
    }
}