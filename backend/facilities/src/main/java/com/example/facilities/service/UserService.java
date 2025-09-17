package com.example.facilities.service;

import com.example.facilities.model.User;
import com.example.facilities.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import jakarta.servlet.http.HttpSession;
import java.util.List;

@Service
@Validated
public class UserService {

    private final UserRepository userRepository;
    private final HttpSession httpSession;

    public UserService(UserRepository userRepository, HttpSession httpSession) {
        this.userRepository = userRepository;
        this.httpSession = httpSession;
    }

    @Transactional
    public User register(@Valid User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new IllegalStateException("Username already taken");
        }
        if (user.getRole() == null || user.getRole().isBlank()) {
            user.setRole("USER");
        }
        User savedUser = userRepository.save(user);
        httpSession.setAttribute("user", savedUser);
        return savedUser;
    }

    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            httpSession.setAttribute("user", user);
            return user;
        }
        throw new IllegalArgumentException("Invalid credentials");
    }

    public User getCurrentUser() {
        return (User) httpSession.getAttribute("user");
    }

    public void logout() {
        httpSession.invalidate();
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }

    @Transactional
    public User update(Long id, @Valid User update) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (update.getUsername() != null && !update.getUsername().isBlank()
                && !update.getUsername().equals(existing.getUsername())) {
            if (userRepository.findByUsername(update.getUsername()) != null) {
                throw new IllegalStateException("Username already taken");
            }
            existing.setUsername(update.getUsername());
        }

        if (update.getPassword() != null && !update.getPassword().isBlank()) {
            existing.setPassword(update.getPassword());
        }

        if (update.getRole() != null && !update.getRole().isBlank()) {
            existing.setRole(update.getRole());
        }

        if (update.getContactNumber() != null) {
            existing.setContactNumber(update.getContactNumber());
        }

        return userRepository.save(existing);
    }

    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("User not found");
        }
        userRepository.deleteById(id);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}

