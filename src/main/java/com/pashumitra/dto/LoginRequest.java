//package com.pashumitra.dto;
//public class LoginRequest {
//
//    private String emailOrMobile;
//    private String password;
//
//    public LoginRequest() {
//    }
//
//    public LoginRequest(String emailOrMobile, String password) {
//        this.emailOrMobile = emailOrMobile;
//        this.password = password;
//    }
//
//    public String getEmailOrMobile() {
//        return emailOrMobile;
//    }
//
//    public void setEmailOrMobile(String emailOrMobile) {
//        this.emailOrMobile = emailOrMobile;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public static class ApiResponse {
//
//        private boolean success;
//        private String message;
//
//        // Default Constructor
//        public ApiResponse() {
//        }
//
//        // Parameterized Constructor
//        public ApiResponse(boolean success, String message) {
//            this.success = success;
//            this.message = message;
//        }
//
//        // Getters and Setters
//        public boolean isSuccess() {
//            return success;
//        }
//
//        public void setSuccess(boolean success) {
//            this.success = success;
//        }
//
//        public String getMessage() {
//            return message;
//        }
//
//        public void setMessage(String message) {
//            this.message = message;
//        }
//    }
//}
//
//
//

package com.pashumitra.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = "Email or Mobile is required")
    @Pattern(
            regexp = "^(^[6-9]\\d{9}$)|(^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$)",
            message = "Enter a valid email address or 10-digit mobile number"
    )
    private String emailOrMobile;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,20}$",
            message = "Password must be 8-20 characters and contain uppercase, lowercase, number and special character"
    )
    private String password;
}
