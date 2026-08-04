package com.pashumitra.controller;

import com.pashumitra.dto.ApiResponse;
import com.pashumitra.dto.LoginRequest;
import com.pashumitra.dto.RegisterRequest;
import com.pashumitra.dto.UserResponse;
import com.pashumitra.entity.Role;
import com.pashumitra.entity.UserEntity;
import com.pashumitra.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@RequestBody RegisterRequest request) {

        return ResponseEntity.ok(userService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request) {

        return ResponseEntity.ok(userService.login(request));
    }

    @GetMapping
    public ResponseEntity<List<UserEntity>> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {

        UserEntity user = userService.getUserById(id);

        if (user == null) {
            return ResponseEntity.badRequest().body("User Not Found");
        }

        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateUser(
            @PathVariable Long id,
            @RequestBody RegisterRequest request) {

        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long id) {

        return ResponseEntity.ok(userService.deleteUser(id));
    }
    @GetMapping("/filter")
    public ResponseEntity<List<UserEntity>> filterUsers(

            @RequestParam(required = false) String fullName,
            @RequestParam(required = false) String mobile,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String village,
            @RequestParam(required = false) String pincode,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) Role role
    ) {

        return ResponseEntity.ok(
                userService.filterUsers(
                        fullName,
                        mobile,
                        email,
                        village,
                        pincode,
                        state,
                        role
                )
        );
    }
}