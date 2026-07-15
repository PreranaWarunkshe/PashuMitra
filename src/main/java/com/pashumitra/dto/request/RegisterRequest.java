package com.pashumitra.dto.request;

import com.pashumitra.entity.Role;

public class RegisterRequest {

    private String fullName;
    private String mobile;
    private String email;
    private String village;
    private String pincode;
    private String state;
    private Role role;
    private String password;

    public RegisterRequest() {
    }

    public RegisterRequest(String fullName, String mobile, String email,
                           String village, String pincode,
                           String state, Role role, String password) {

        this.fullName = fullName;
        this.mobile = mobile;
        this.email = email;
        this.village = village;
        this.pincode = pincode;
        this.state = state;
        this.role = role;
        this.password = password;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}