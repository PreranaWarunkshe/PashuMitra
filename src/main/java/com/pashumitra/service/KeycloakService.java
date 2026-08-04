
package com.pashumitra.service;

import com.pashumitra.dto.LoginRequest;
import com.pashumitra.dto.RegisterRequest;

import java.util.Map;


public interface KeycloakService {


    String createUser(RegisterRequest request);
//    boolean loginUser(LoginRequest request);
    Map<String, Object> loginUser(LoginRequest request);

}