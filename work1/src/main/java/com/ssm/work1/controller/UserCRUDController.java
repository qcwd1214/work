package com.ssm.work1.controller;

import com.ssm.work1.pojo.User;
import com.ssm.work1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController = @Controller + @ResponseBody，自动把对象转JSON
@RestController
public class UserCRUDController {
    // 注入业务层
    @Autowired
    private UserService userServiceImpl;

    // 查询所有 GET请求，查询只用GET
    @GetMapping("/user/findAllUsers")
    public List<User> findAllUsers(){
        return userServiceImpl.selectAll();
    }

    // 路径传参查询id，{id}占位，@PathVariable接收路径数字
    @GetMapping("/user/findUserById/{id}")
    public User findUserById(@PathVariable int id){
        return userServiceImpl.selectByid(id);
    }

    // 新增 POST，PPT用表单传参，不加@RequestBody！
    @PostMapping("/user/insertUser")
    public Integer insertUser(User user){
        return userServiceImpl.insertUser(user);
    }

    // 修改 PUT
    @PutMapping("/user/updateUser")
    public Integer updateUser(User user){
        return userServiceImpl.updateUser(user);
    }

    // 删除 DELETE，参数拼接?userId=1
    @DeleteMapping("/user/deleteUser")
    public Integer deleteUser(Integer userId){
        return userServiceImpl.deleteUser(userId);
    }
}
