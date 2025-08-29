package com.example.bookstore_api.controller;

import com.example.bookstore_api.controller.AuthController;

import com.example.bookstore_api.entity.User;
import com.example.bookstore_api.repository.UserRepository;
import com.example.bookstore_api.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import java.util.HashMap;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@WebMvcTest(BookController.class)
@ActiveProfiles("test")
class AuthControllerTest {

    @Test
    void testRegisterNewUser() {
        UserRepository userRepo = mock(UserRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        JwtUtil jwtUtil = mock(JwtUtil.class);

        when(userRepo.existsByEmail("test@test.com")).thenReturn(false);
        when(userRepo.existsByUsername("testuser")).thenReturn(false);
        when(encoder.encode("password")).thenReturn("encoded");

        AuthController controller = new AuthController(userRepo, encoder, jwtUtil);

        User user = new User();
        user.setEmail("test@test.com");
        user.setUsername("testuser");
        user.setPassword("password");

        var response = controller.register(user);

        assertEquals("User registered successfully", response.get("message"));
        verify(userRepo).save(any(User.class));
    }

    @Test
    void testLoginSuccess() {
        UserRepository userRepo = mock(UserRepository.class);
        PasswordEncoder encoder = mock(PasswordEncoder.class);
        JwtUtil jwtUtil = mock(JwtUtil.class);

        User dbUser = new User();
        dbUser.setEmail("test@test.com");
        dbUser.setPassword("encoded");
        dbUser.setRole("USER");

        when(userRepo.findByEmail("test@test.com")).thenReturn(Optional.of(dbUser));
        when(encoder.matches("password", "encoded")).thenReturn(true);
        when(jwtUtil.generateToken("test@test.com", "USER")).thenReturn("jwt-token");

        AuthController controller = new AuthController(userRepo, encoder, jwtUtil);

        HashMap<String, String> loginReq = new HashMap<>();
        loginReq.put("email", "test@test.com");
        loginReq.put("password", "password");

        var response = controller.login(loginReq);

        assertEquals("jwt-token", response.get("token"));
    }
}

