package org.example.entity;

/**
 * 用户实体类
 * 用于表示系统中的用户信息，包含用户的基本属性如ID、姓名、年龄、性别和电话号码
 */
public class User {

    /**
     * 用户唯一标识符
     */
    private Integer id;

    /**
     * 用户姓名
     */
    private String name;

    /**
     * 用户年龄
     */
    private Short age;

    /**
     * 用户性别
     */
    private Short gender;

    /**
     * 用户电话号码
     */
    private String phone;

    /**
     * 默认构造函数
     * 创建一个空的User对象
     */
    public User() {
    }

    /**
     * 带参数的构造函数
     * 根据提供的参数创建User对象
     *
     * @param id 用户唯一标识符
     * @param name 用户姓名
     * @param age 用户年龄
     * @param gender 用户性别
     * @param phone 用户电话号码
     */
    public User(Integer id, String name, Short age, Short gender, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }

    /**
     * 获取用户ID
     *
     * @return 返回用户的唯一标识符
     */
    public Integer getId() {
        return id;
    }

    /**
     * 设置用户ID
     *
     * @param id 用户的唯一标识符
     */
    public void setId(Integer id) {
        this.id = id;
    }

    /**
     * 获取用户名字
     *
     * @return 返回用户的姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置用户名字
     *
     * @param name 用户的姓名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取用户年龄
     *
     * @return 返回用户的年龄
     */
    public Short getAge() {
        return age;
    }

    /**
     * 设置用户年龄
     *
     * @param age 用户的年龄
     */
    public void setAge(Short age) {
        this.age = age;
    }

    /**
     * 获取用户性别
     *
     * @return 返回用户的性别
     */
    public Short getGender() {
        return gender;
    }

    /**
     * 设置用户性别
     *
     * @param gender 用户的性别
     */
    public void setGender(Short gender) {
        this.gender = gender;
    }

    /**
     * 获取用户电话号码
     *
     * @return 返回用户的电话号码
     */
    public String getPhone() {
        return phone;
    }

    /**
     * 设置用户电话号码
     *
     * @param phone 用户的电话号码
     */
    public void setPhone(String phone) {
        this.phone = phone;
    }

}
