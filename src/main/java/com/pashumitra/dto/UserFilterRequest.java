package com.pashumitra.dto;
import com.pashumitra.entity.Role;
import lombok.Data;

@Data
public class UserFilterRequest {

    private String fullName;
    private String mobile;
    private String email;
    private String village;
    private String pincode;
    private String state;
    private Role role;
}