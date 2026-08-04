
package com.pashumitra.dto;

import lombok.*;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse {

    private boolean success;
    private String message;

}