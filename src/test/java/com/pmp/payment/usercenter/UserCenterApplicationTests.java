package com.pmp.payment.usercenter;

import com.pmp.payment.usercenter.mapper.UserInfoMapper;
import com.pmp.payment.usercenter.model.UserInfo;
import jakarta.annotation.Resource;
import org.junit.Assert;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserCenterApplicationTests {


    @Resource
    private UserInfoMapper userInfoMapper;

    @Test
    void contextLoads() {
        System.out.println("contextLoads");
    }


    @Test
    public void testSelect() {
        System.out.println("- - - - - selectAll method test ------");
        List<UserInfo> userList = userInfoMapper.selectList(null);
        Assert.assertEquals(2, userList.size() );
        userList.forEach(System.out::println);
    }


}
