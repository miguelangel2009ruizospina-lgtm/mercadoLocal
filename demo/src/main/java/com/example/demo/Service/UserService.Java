package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Model.User;
import com.example.demo.Repository.UserRepository;

@service
public class UserService {
    private final UserRepository userREpository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    public User createUser(Usar userParaActualizar) {
        return userRepository.save(userParaActualizar);
    }
    public void deleteUser(User userParaEliminar) {
        userRepository.delete(userParaEliminar);
    }
}