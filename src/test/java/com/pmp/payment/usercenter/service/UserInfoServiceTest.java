package com.pmp.payment.usercenter.service;

import com.pmp.payment.usercenter.model.UserInfo;
import jakarta.annotation.Resource;
import org.apache.ibatis.logging.stdout.StdOutImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;



/**
 * @author: Peng Lei
 * @date: 2026/03/13
 * @version: 1.0
 */
@SpringBootTest
class UserInfoServiceTest {

    @Resource
    UserInfoService userInfoService;

    @Test
    public void testAddUserInfo() {
        UserInfo userInfo = new UserInfo();

        userInfo.setUsername("dogPeng");
        userInfo.setUserAccount("aaa123456");
        userInfo.setAvatarUrl("");
        userInfo.setGender(0);
        userInfo.setUserPassword("xxx");
        userInfo.setPhone("123");
        userInfo.setEmail("");
        userInfo.setUserStatus(0);

        boolean res = userInfoService.save(userInfo);
        System.out.println( res );
        System.out.println( userInfo.getId()  );
    }

    @Test
    void userRegister() {
        String userAccount = "yupi11";
        String userPassword = "aaaabbbddess";
        String checkPassword = "aaaabbbddess";
        long result = userInfoService.userRegister(userAccount, userPassword, checkPassword);
        Assertions.assertEquals(2, result);

        userAccount = "dogPeng";
        result = userInfoService.userRegister(userAccount, userPassword, checkPassword);
        Assertions.assertEquals(-1, result);

    }


}