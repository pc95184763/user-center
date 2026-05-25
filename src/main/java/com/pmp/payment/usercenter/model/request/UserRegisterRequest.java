package com.pmp.payment.usercenter.model.request;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 *
 * @author: Peng Lei
 * @date: 2026/04/12
 * @version: 1.0
 */
@Data
public class UserRegisterRequest implements Serializable {

    private static final long serialVersionUID = 1L;


    private String userAccount;

    private String userPassword;

    private String checkPassword;

}
