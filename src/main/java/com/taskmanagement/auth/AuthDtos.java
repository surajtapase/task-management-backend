package com.taskmanagement.auth;
import jakarta.validation.constraints.*;
public final class AuthDtos { private AuthDtos(){} public record RegisterRequest(@NotBlank @Size(max=100) String name,@NotBlank @Email @Size(max=120) String email,@NotBlank @Size(min=8,max=100) String password){} public record LoginRequest(@NotBlank @Email String email,@NotBlank String password){} public record AuthResponse(String token,String tokenType,UserResponse user){} public record UserResponse(String id,String name,String email){} public record UpdateProfileRequest(@NotBlank @Size(max=100) String name){} }
