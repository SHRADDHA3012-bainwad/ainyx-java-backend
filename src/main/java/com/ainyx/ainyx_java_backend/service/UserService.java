package com.ainyx.ainyx_java_backend.service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ainyx.ainyx_java_backend.model.User;
import com.ainyx.ainyx_java_backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // private int calculateAge(String dob) {
    //     DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    //     LocalDate birthDate = LocalDate.parse(dob, formatter);
    //     LocalDate today = LocalDate.now();
    //     return Period.between(birthDate, today).getYears();
    // }
    private int calculateAge(String dob) {
    if (dob == null || dob.isEmpty()) return 0;
    LocalDate birthDate = LocalDate.parse(dob);
    LocalDate today = LocalDate.now();
    return Period.between(birthDate, today).getYears();
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User getUserById(int id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setAge(calculateAge(user.getDob()));
        return user;
    }

   public User updateUser(int id, User updatedUser) {
    User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    user.setName(updatedUser.getName());
    user.setDob(updatedUser.getDob());
    User saved = userRepository.save(user);
    saved.setAge(calculateAge(saved.getDob()));
    return saved;
}

    public void deleteUser(int id) {
        userRepository.deleteById(id);
    }

    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        for (User user : users) {
            user.setAge(calculateAge(user.getDob()));
        }
        return users;
    }
}