package org.example.controller;

import org.example.entity.User;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户控制器类
 * 提供用户相关的REST API接口
 */
@RestController
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 根据ID查询用户信息
     *
     * @param id 用户ID
     * @return 查询到的用户对象，如果不存在则返回null
     */
    @RequestMapping("/findById")
    public User findById(Integer id) {
        return    userService.findById(id);
    }

}
