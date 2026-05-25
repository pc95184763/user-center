package com.pmp.payment.usercenter.service.impl;
import java.util.Date;
import java.net.http.HttpRequest;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.pmp.payment.usercenter.constant.UserConstant;
import com.pmp.payment.usercenter.model.UserInfo;
import com.pmp.payment.usercenter.service.UserInfoService;
import com.pmp.payment.usercenter.mapper.UserInfoMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
* @author penglei
* @description 针对表【user_info】的数据库操作Service实现
* @createDate 2026-03-13 16:33:59
*/
@Service
@Slf4j
public class UserInfoServiceImpl extends ServiceImpl<UserInfoMapper, UserInfo>
    implements UserInfoService{


    final static String SALT = "yupi";



    @Resource
    UserInfoMapper userInfoMapper;

    @Override
    public long userRegister(String userAccount, String userPassword, String checkPassword) {
        if (StringUtils.isAnyBlank(userAccount, userPassword, checkPassword)) {
            return -1;
        }
        if ( userAccount.length() < 4) {
            return -1;
        }
        if (userPassword.length() < 8 || checkPassword.length() < 8) {
            return -1;
        }
//         校验帐号
//        String validPattern = "\\pP|\\pS|\\s+";
//        Matcher matcher = Pattern.compile(validPattern).matcher(userAccount);
//        if (!matcher.find()) {
//            return  -1;
//        }

        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("userAccount", userAccount);
        long count = this.count( queryWrapper);
        if ( count > 0 ) {
            return -1;
        }
//        加密

        String encryptedPassword = DigestUtils.md5DigestAsHex( (SALT + userPassword).getBytes() );
//        插入数据
        UserInfo userInfo = new UserInfo();
        userInfo.setUserAccount(userAccount);
        userInfo.setUsername(userAccount);

        userInfo.setUserPassword(encryptedPassword);
        boolean saveResult = this.save(userInfo);
        if ( !saveResult ) {
            return -1;
        }
        return userInfo.getId();

    }


    @Override
    public UserInfo userLogin(String userAccount, String userPassword,  HttpServletRequest request) {
        if (StringUtils.isAnyBlank(userAccount, userPassword)) {
            return null;
        }
        if ( userAccount.length() < 4) {
            return null;
        }
        if (userPassword.length() < 8 ) {
            return null;
        }
        //    String validPattern = "[`~!@#]";

        //2. 加密
        String encryptPassword = DigestUtils.md5DigestAsHex( (SALT + userPassword).getBytes() );
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("userAccount", userAccount);
        queryWrapper.eq("userPassword", encryptPassword );

        UserInfo userInfo = userInfoMapper.selectOne(queryWrapper);

        if ( userInfo == null ) {
            log.info("user login failed, user account cannot match userPassword");
            return null;
        }

        //3. 用户脱敏
        UserInfo safetyUser = new UserInfo();
        safetyUser.setId(userInfo.getId() );
        safetyUser.setUsername(userInfo.getUsername());
        safetyUser.setUserAccount(userInfo.getUserAccount());
        safetyUser.setAvatarUrl(userInfo.getAvatarUrl());
        safetyUser.setGender(userInfo.getGender());

        safetyUser.setPhone(userInfo.getPhone() );
        safetyUser.setEmail(userInfo.getEmail() );
        safetyUser.setUserStatus(0);
        safetyUser.setCreateTime(new Date());
        safetyUser.setUpdateTime(new Date());

        //4. 记录用户的登录态
        request.getSession().setAttribute(UserConstant.USER_LOGIN_STATE, userInfo );

        return safetyUser;
        
    }

}




