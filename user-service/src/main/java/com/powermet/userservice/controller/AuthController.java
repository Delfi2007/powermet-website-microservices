package com.powermet.userservice.controller;

import com.powermet.userservice.dto.LoginRequest;
import com.powermet.userservice.dto.LoginResponse;
import com.powermet.userservice.dto.UserInfo;
import com.powermet.userservice.entity.User;
import com.powermet.userservice.service.JwtTokenService;
import com.powermet.userservice.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private JwtTokenService jwtTokenService;
    
    @Autowired
    private UserService userService;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // Authenticate user
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );
            
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            User user = userService.findByEmail(loginRequest.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Check if account is locked
            if (user.isAccountLocked()) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Account is locked due to multiple failed login attempts"));
            }
            
            // Reset failed login attempts on successful login
            userService.resetFailedLoginAttempts(user.getEmail());
            
            // Update last login time
            user.setLastLogin(LocalDateTime.now());
            userService.saveUser(user);
            
            // Generate JWT tokens
            String token = jwtTokenService.generateToken(userDetails);
            String refreshToken = jwtTokenService.generateRefreshToken(userDetails);
            
            // Create user info
            UserInfo userInfo = new UserInfo(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getFirstName(),
                    user.getLastName(),
                    user.getRole().name(),
                    user.getMeterSerialNumber(),
                    user.getDiscomRegion()
            );
            
            LoginResponse response = new LoginResponse(
                    token,
                    refreshToken,
                    jwtTokenService.getExpirationTime(),
                    userInfo
            );
            
            return ResponseEntity.ok(response);
            
        } catch (BadCredentialsException e) {
            // Handle failed login attempt
            userService.incrementFailedLoginAttempts(loginRequest.getEmail());
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Invalid email or password"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Login failed: " + e.getMessage()));
        }
    }
    
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshToken(@RequestParam String refreshToken) {
        try {
            if (!jwtTokenService.validateToken(refreshToken)) {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid refresh token"));
            }
            
            String username = jwtTokenService.extractUsername(refreshToken);
            UserDetails userDetails = userService.loadUserByUsername(username);
            
            if (jwtTokenService.isTokenValid(refreshToken, userDetails)) {
                String newToken = jwtTokenService.generateToken(userDetails);
                String newRefreshToken = jwtTokenService.generateRefreshToken(userDetails);
                
                User user = userService.findByEmail(username)
                        .orElseThrow(() -> new RuntimeException("User not found"));
                
                UserInfo userInfo = new UserInfo(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getRole().name(),
                        user.getMeterSerialNumber(),
                        user.getDiscomRegion()
                );
                
                LoginResponse response = new LoginResponse(
                        newToken,
                        newRefreshToken,
                        jwtTokenService.getExpirationTime(),
                        userInfo
                );
                
                return ResponseEntity.ok(response);
            } else {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid refresh token"));
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ErrorResponse("Token refresh failed: " + e.getMessage()));
        }
    }
    
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestHeader("Authorization") String token) {
        // In a production system, you would add the token to a blacklist
        // For now, we'll just return success
        return ResponseEntity.ok(new SuccessResponse("Logged out successfully"));
    }
    
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken(@RequestHeader("Authorization") String token) {
        try {
            if (token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            
            if (jwtTokenService.validateToken(token)) {
                String username = jwtTokenService.extractUsername(token);
                User user = userService.findByEmail(username)
                        .orElseThrow(() -> new RuntimeException("User not found"));
                
                UserInfo userInfo = new UserInfo(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail(),
                        user.getFirstName(),
                        user.getLastName(),
                        user.getRole().name(),
                        user.getMeterSerialNumber(),
                        user.getDiscomRegion()
                );
                
                return ResponseEntity.ok(userInfo);
            } else {
                return ResponseEntity.badRequest()
                        .body(new ErrorResponse("Invalid token"));
            }
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ErrorResponse("Token validation failed: " + e.getMessage()));
        }
    }
    
    // Helper classes for responses
    static class ErrorResponse {
        private String error;
        private long timestamp = System.currentTimeMillis();
        
        public ErrorResponse(String error) {
            this.error = error;
        }
        
        public String getError() { return error; }
        public void setError(String error) { this.error = error; }
        public long getTimestamp() { return timestamp; }
        public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    }
    
    static class SuccessResponse {
        private String message;
        private long timestamp = System.currentTimeMillis();
        
        public SuccessResponse(String message) {
            this.message = message;
        }
        
        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }
        public long getTimestamp() { return timestamp; }
        public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    }
}