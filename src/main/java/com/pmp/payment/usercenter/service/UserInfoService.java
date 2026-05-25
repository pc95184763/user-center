package com.pmp.payment.usercenter.service;

import com.pmp.payment.usercenter.model.UserInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletRequest;

import java.net.http.HttpRequest;

/**
* @author penglei
* @description 针对表【user_info】的数据库操作Service
* @createDate 2026-03-13 16:33:59
*/
public interface UserInfoService extends IService<UserInfo> {



    /**
     *
     * @param userAccount 用户帐户
     * @param userPassword 用户密码
     * @param checkPassword 用户复检密码
     * @return
     */
    long userRegister(String userAccount, String userPassword, String checkPassword);

    /**
     * 用户登录
     *
     * @param userAccount
     * @param userPassword
     * @param checkPassword
     * @param request
     * @return
     */
    UserInfo userLogin(String userAccount, String userPassword, HttpServletRequest request ) ;
}
