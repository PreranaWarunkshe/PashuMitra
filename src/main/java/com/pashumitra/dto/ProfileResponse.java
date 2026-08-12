package com.pashumitra.dto;
import com.pashumitra.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfileResponse {

    private Long id;

    private String keycloakId;

    private String fullName;

    private String email;

    private String mobile;

    private String village;

    private String state;

    private String pincode;

    private Role role;

}