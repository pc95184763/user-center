package com.pmp.payment.usercenter;


import com.pmp.payment.usercenter.mapper.UserMapper;
import com.pmp.payment.usercenter.model.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * @author: Peng Lei
 * @date: 2026/03/05
 * @version: 1.0
 */
@SpringBootTest
public class Test1 {
    @Resource
    private UserMapper userMapper;

    @Test
    public void testSelect() {
        System.out.println(" ------ select All method test -------");
        List<User> 
    }

}
