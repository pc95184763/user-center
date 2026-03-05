package com.pmp.payment.usercenter.model;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author: Peng Lei
 * @date: 2026/03/05
 * @version: 1.0
 */
@Data
public class User {
    private Long id;
    private String name;
    private Integer age;
    private String email;
}
