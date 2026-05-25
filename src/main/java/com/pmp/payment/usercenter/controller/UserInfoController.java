package com.pmp.payment.usercenter.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.pmp.payment.usercenter.constant.UserConstant;
import com.pmp.payment.usercenter.model.UserInfo;
import com.pmp.payment.usercenter.model.request.UserLoginReq;
import com.pmp.payment.usercenter.model.request.UserRegisterRequest;
import com.pmp.payment.usercenter.service.UserInfoService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author: Peng Lei
 * @date: 2026/04/12
 * @version: 1.0
 */
@RestController
@RequestMapping("/user")
public class UserInfoController {

    @Resource
    private UserInfoService userInfoService;

    @PostMapping("/register")
    public Long userRegister(@RequestBody UserRegisterRequest  req) {
        if ( req == null ) {
            return null;
        }
        String userAccount = req.getUserAccount();
        String userPassword = req.getUserPassword();
        String checkPassword = req.getCheckPassword();


        if ( StringUtils.isAnyBlank(userAccount, userPassword, checkPassword) ) {
            return null;
        }

        return userInfoService.userRegister(userAccount, userPassword, checkPassword);
    }


    @PostMapping("/login")
    public UserInfo userLogin(@RequestBody UserLoginReq req, HttpServletRequest request) {
        if ( req == null ) {
            return null;
        }
        String username = req.getUsername();
        String password = req.getPassword();

        if ( StringUtils.isAnyBlank(username, password) ) {
            return null;
        }
        return userInfoService.userLogin(username, password, request);
    }

    @GetMapping("/search")
    public List<UserInfo> searchUsersList(@RequestParam String userName, HttpServletRequest request) {
        if ( !isAdmin(request) ) {
            return new ArrayList<>();
        }
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        if ( StringUtils.isNoneBlank(userName) ) {
            queryWrapper.like("username", userName);
        }
        return userInfoService.list();
    }

    @PostMapping("/delete")
    public boolean deleteUser(@RequestBody long id, HttpServletRequest req) {
        isAdmin(req);
        if ( id <= 0 ) {
            return false;
        }
        return userInfoService.removeById(id);
    }

    /**
     * 
     * @param request
     * @return
     */
    private boolean isAdmin(HttpServletRequest request) {
        Object userObj = request.getSession().getAttribute(  UserConstant.USER_LOGIN_STATE);
        UserInfo user = (UserInfo)userObj;
        if ( user == null || user.getRole() != UserConstant.ADMIN_ROLE ) {
            return false;
        }
        return true;
    }





}



