package com.yupi.yupicturebackend.service;

import com.yupi.yupicturebackend.model.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import javax.servlet.http.HttpServletRequest;

/**
* @author 87233
* @description 针对表【user(用户)】的数据库操作Service
* @createDate 2026-12-08 10:32:18
*/
public interface UserService extends IService<User> {
    /**
     * 用户注册
     *
     * @param userAccount   用户账户
     * @param userPassword  用户密码
     * @param checkPassword 校验密码
     * @return 新用户id
     */

    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 用户登录
     * @param userAccount  用户账户
     * @param userPassword 用户密码
     * @param request
     * @return 脱敏后的用户信息
     */
    LogjinUserVO userLogin(String userAccount, String userPassword, HttpServletRequest request);

    /**
     * 获取加密后密码
     * @param userPassword
     * @return
     */
    String getEncryptPassword(String userPassword);
}
