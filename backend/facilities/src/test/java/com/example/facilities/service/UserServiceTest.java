package com.example.facilities.service;

import com.example.facilities.model.User;
import com.example.facilities.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private HttpSession httpSession;

    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterSuccess() {
        User user = new User(null, "testuser", "password123", "USER", "1234567890");
        when(userRepository.findByUsername("testuser")).thenReturn(null);
        when(userRepository.save(any(User.class))).thenReturn(user);

        User result = userService.register(user);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        assertEquals("USER", result.getRole());
        verify(httpSession).setAttribute("user", user);
    }

    @Test
    void testRegisterUsernameTaken() {
        User user = new User(null, "testuser", "password123", "USER", "1234567890");
        when(userRepository.findByUsername("testuser")).thenReturn(new User());

        assertThrows(IllegalStateException.class, () -> userService.register(user));
    }

    @Test
    void testLoginSuccess() {
        User user = new User(1L, "testuser", "password123", "USER", "1234567890");
        when(userRepository.findByUsername("testuser")).thenReturn(user);

        User result = userService.login("testuser", "password123");

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        verify(httpSession).setAttribute("user", user);
    }

    @Test
    void testLoginInvalidCredentials() {
        when(userRepository.findByUsername("testuser")).thenReturn(null);

        assertThrows(IllegalArgumentException.class, () -> userService.login("testuser", "wrong"));
    }

    @Test
    void testGetCurrentUser() {
        User user = new User(1L, "testuser", "password123", "USER", "1234567890");
        when(httpSession.getAttribute("user")).thenReturn(user);

        User result = userService.getCurrentUser();

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
    }

    @Test
    void testUpdateUser() {
        User existing = new User(1L, "testuser", "password123", "USER", "1234567890");
        User update = new User(null, "newuser", "newpassword", "ADMIN", "0987654321");
        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.findByUsername("newuser")).thenReturn(null);
        when(userRepository.save(any(User.class))).thenReturn(existing);

        User result = userService.update(1L, update);

        assertNotNull(result);
        assertEquals("newuser", result.getUsername());
        assertEquals("ADMIN", result.getRole());
        assertEquals("0987654321", result.getContactNumber());
    }
}

