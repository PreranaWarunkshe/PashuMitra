//package com.pashumitra.dto;
//
//import com.pashumitra.entity.Role;
//import lombok.Getter;
//
//@Getter
//public class RegisterRequest {
//
//    private String fullName;
//    private String mobile;
//    private String email;
//    private String village;
//    private String pincode;
//    private String state;
//    private Role role;
//    private String password;
//    private boolean deleted;
//
//    public RegisterRequest() {
//    }
//
//    public RegisterRequest(String fullName, String mobile, String email,
//                           String village, String pincode,
//                           String state, Role role,
//                           String password, boolean deleted) {
//
//        this.fullName = fullName;
//        this.mobile = mobile;
//        this.email = email;
//        this.village = village;
//        this.pincode = pincode;
//        this.state = state;
//        this.role = role;
//        this.password = password;
//        this.deleted = deleted;
//    }
//
//    public void setFullName(String fullName) {
//        this.fullName = fullName;
//    }
//
//    public void setMobile(String mobile) {
//        this.mobile = mobile;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public void setVillage(String village) {
//        this.village = village;
//    }
//
//    public void setPincode(String pincode) {
//        this.pincode = pincode;
//    }
//
//    public void setState(String state) {
//        this.state = state;
//    }
//
//    public void setRole(Role role) {
//        this.role = role;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public void setDeleted(boolean deleted) {
//        this.deleted = deleted;
//    }
//}

package com.pashumitra.dto;

import com.pashumitra.entity.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "Full Name is required")
    @Pattern(
            regexp = "^[A-Za-z ]{3,50}$",
            message = "Full Name must contain only letters and spaces (3-50 characters)"
    )
    private String fullName;

    @NotBlank(message = "Mobile Number is required")
    @Pattern(
            regexp = "^[6-9][0-9]{9}$",
            message = "Enter a valid 10-digit mobile number"
    )
    private String mobile;

    @NotBlank(message = "Email is required")
    @Pattern(
            regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "Enter a valid email address"
    )
    private String email;

    @NotBlank(message = "Village is required")
    @Pattern(
            regexp = "^[A-Za-z ]{2,50}$",
            message = "Village must contain only letters and spaces"
    )
    private String village;

    @NotBlank(message = "State is required")
    @Pattern(
            regexp = "^[A-Za-z ]{2,50}$",
            message = "State must contain only letters and spaces"
    )
    private String state;

    @NotBlank(message = "Pincode is required")
    @Pattern(
            regexp = "^[1-9][0-9]{5}$",
            message = "Enter a valid 6-digit pincode"
    )
    private String pincode;

    @NotNull(message = "Role is required")
    private Role role;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$",
            message = "Password must contain 8-20 characters, one uppercase, one lowercase, one number and one special character"
    )
    private String password;
}