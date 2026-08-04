package com.pashumitra.service.impl;


import com.pashumitra.dto.LoginRequest;
import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.service.KeycloakService;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;


import java.util.*;

@Service
public class KeycloakServiceImpl implements KeycloakService {
    @Value("${keycloak.server-url}")
    private String serverUrl;
    @Value("${keycloak.realm}")
    private String realm;
    @Value("${keycloak.admin-username}")
    private String adminUsername;
    @Value("${keycloak.admin-password}")
    private String adminPassword;
    private final RestTemplate restTemplate =
            new RestTemplate();
    @Override
    public String createUser(RegisterRequest request) {
        String token = getAdminToken();
        String url =
                serverUrl
                        + "/admin/realms/"
                        + realm
                        + "/users";
        Map<String,Object> user =
                new HashMap<>();
        user.put("username", request.getEmail());
        user.put("email", request.getEmail());

        user.put("firstName", request.getFullName());
        user.put("lastName", "User");

        user.put("enabled", true);
        user.put("emailVerified", true);
        Map<String,Object> credential =
                new HashMap<>();
        credential.put(
                "type",
                "password"
        );
        credential.put(
                "value",
                request.getPassword()
        );
        credential.put(
                "temporary",
                false
        );
        user.put(
                "credentials",
                List.of(credential)
        );
        HttpHeaders headers =
                new HttpHeaders();
        headers.setContentType(
                MediaType.APPLICATION_JSON
        );
        headers.setBearerAuth(token);
        HttpEntity<Map<String,Object>> entity =
                new HttpEntity<>(
                        user,
                        headers
                );
        ResponseEntity<Void> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        entity,
                        Void.class
                );
        if(response.getStatusCode()
                == HttpStatus.CREATED){
            String location =
                    response.getHeaders()
                            .getLocation()
                            .toString();
            return location.substring(
                    location.lastIndexOf("/")+1
            );

        }
        throw new RuntimeException(
                "Keycloak user creation failed"
        );
    }
    private String getAdminToken(){
        String url =
                serverUrl
                        + "/realms/master/protocol/openid-connect/token";
        HttpHeaders headers =
                new HttpHeaders();
        headers.setContentType(
                MediaType.APPLICATION_FORM_URLENCODED
        );
        MultiValueMap<String,String> body =
                new LinkedMultiValueMap<>();
        body.add(
                "client_id",
                "admin-cli"
        );
        body.add(
                "username",
                adminUsername
        );
        body.add(
                "password",
                adminPassword
        );
        body.add(
                "grant_type",
                "password"
        );
        HttpEntity<MultiValueMap<String,String>> request =
                new HttpEntity<>(
                        body,
                        headers
                );
        Map response =
                restTemplate.postForObject(
                        url,
                        request,
                        Map.class
                );
        return response
                .get("access_token")
                .toString();
    }
    @Override
//    public boolean loginUser(LoginRequest request)
    public Map<String, Object> loginUser(LoginRequest request){

        try {

            String tokenUrl =
                    serverUrl
                            + "/realms/"
                            + realm
                            + "/protocol/openid-connect/token";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

            MultiValueMap<String, String> body =
                    new LinkedMultiValueMap<>();

            body.add("client_id", "Pashumitra_Frontend");

            body.add("grant_type", "password");

            body.add("username", request.getEmailOrMobile());

            body.add("password", request.getPassword());

            HttpEntity<MultiValueMap<String, String>> entity =
                    new HttpEntity<>(body, headers);

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(
                            tokenUrl,
                            entity,
                            Map.class
                    );
            return response.getBody();
        } catch (Exception e) {

            return null;

        }

    }
    }

