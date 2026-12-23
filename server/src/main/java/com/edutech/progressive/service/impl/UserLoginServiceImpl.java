package com.edutech.progressive.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.edutech.progressive.repository.UserRepository;

@Service
public class UserLoginServiceImpl implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<com.edutech.progressive.entity.User> getAllUsers() {

        return userRepository.findAll();
    }

    public Optional<com.edutech.progressive.entity.User> getUserById(
            Integer userId) {

        return userRepository.findById(userId);
    }

    public com.edutech.progressive.entity.User createUser(
            com.edutech.progressive.entity.User user) {

        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new IllegalArgumentException(
                    "Username already exists");
        }

        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new IllegalArgumentException(
                    "Email already exists");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword()));

        return userRepository.save(user);
    }

    public com.edutech.progressive.entity.User updateUser(
            com.edutech.progressive.entity.User user) {

        return userRepository.save(user);
    }

    public void deleteUser(Integer id) {

        userRepository.deleteById(id);
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        com.edutech.progressive.entity.User user =
                userRepository.findByUsername(username);

        if (user == null) {
            throw new UsernameNotFoundException(
                    "User not found: " + username);
        }

        String role = user.getRole();

        if (role.startsWith("ROLE_")) {
            role = role.substring(5);
        }

        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(role)
                .build();
    }
}
