package com.example.securecustomerapi.controller;

import com.example.securecustomerapi.dto.*;
import com.example.securecustomerapi.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        LoginResponseDTO response = userService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody RegisterRequestDTO registerRequest) {
        UserResponseDTO response = userService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping("/me")
    public ResponseEntity<UserResponseDTO> getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        UserResponseDTO user = userService.getCurrentUser(username);
        return ResponseEntity.ok(user);
    }
    
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout() {
        // In JWT, logout is handled client-side by removing token
        Map<String, String> response = new HashMap<>();
        response.put("message", "Logged out successfully. Please remove token from client.");
        return ResponseEntity.ok(response);
    }

    @PutMapping("/change-password")
public ResponseEntity<Map<String, String>> changePassword(
        @Valid @RequestBody ChangePasswordDTO dto
) {
    // 1. Get current authenticated user
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String username = authentication.getName();

    // 2. Delegate logic to service
    userService.changePassword(username, dto);

    // 3. Return success response
    Map<String, String> response = new HashMap<>();
    response.put("message", "Password changed successfully");

    return ResponseEntity.ok(response);
}

@PostMapping("/forgot-password")
public ResponseEntity<Map<String, String>> forgotPassword(@RequestBody ForgotPasswordRequest dto) {
    String token = userService.generateResetToken(dto.getEmail());
    Map<String, String> response = new HashMap<>();
    response.put("resetToken", token);
    return ResponseEntity.ok(response);
}

@PostMapping("/reset-password")
public ResponseEntity<Map<String, String>> resetPassword(@RequestBody ResetPasswordRequest dto) {
    userService.resetPassword(dto.getToken(), dto.getNewPassword());
    Map<String, String> response = new HashMap<>();
    response.put("message", "Password reset successfully");
    return ResponseEntity.ok(response);
}

@GetMapping("/users/profile")
public ResponseEntity<UserResponseDTO> getProfile() {

    Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

    String username = authentication.getName();

    UserResponseDTO user = userService.getCurrentUser(username);

    return ResponseEntity.ok(user);
}

@PutMapping("/users/profile")
public ResponseEntity<UserResponseDTO> updateProfile(
        @Valid @RequestBody UpdateProfileDTO dto) {

    // 1. Lấy user hiện tại từ SecurityContext
    Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

    String username = authentication.getName();

    // 2. Gọi service update profile
    UserResponseDTO updatedUser =
            userService.updateProfile(username, dto);

    // 3. Trả về user đã cập nhật
    return ResponseEntity.ok(updatedUser);
}


@DeleteMapping("/users/account")
public ResponseEntity<Map<String, String>> deleteAccount(
        @RequestParam String password) {

    // 1. Get current authenticated user
    Authentication authentication =
            SecurityContextHolder.getContext().getAuthentication();

    String username = authentication.getName();

    // 2. Delegate to service
    userService.deleteAccount(username, password);

    // 3. Return success message
    Map<String, String> response = new HashMap<>();
    response.put("message", "Account deleted (deactivated) successfully");

    return ResponseEntity.ok(response);
}


}


