package org.example.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.example.entity.User;

/**
 * 用户数据访问层接口
 * 提供用户相关的数据库操作方法
 */
@Mapper
public interface UserMapper {

    /**
     * 根据用户ID查询用户信息
     *
     * @param id 用户唯一标识符
     * @return User 用户实体对象，如果未找到则返回null
     */
    @Select("select * from user where id = #{id}")
    public User findById(Integer id);

}
