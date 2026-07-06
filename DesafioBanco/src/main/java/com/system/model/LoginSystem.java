package com.system.model;

import com.system.util.SimpleSha256;

public class LoginSystem {

    public boolean isLogin(String oldPassword, String password){
        return SimpleSha256.verify(oldPassword,password);
    }
}
