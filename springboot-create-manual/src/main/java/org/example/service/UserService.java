package org.example.service;

import org.example.entity.User;

/**
 * 用户服务接口
 * 提供用户相关的业务操作方法
 */
public interface UserService {

    /**
     * 根据ID查找用户
     *
     * @param id 用户ID，用于查询指定的用户记录
     * @return 返回与ID匹配的User对象，如果未找到则返回null
     */
    public User findById(Integer id);
}
