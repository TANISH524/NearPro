package com.NearPro.NearPro.service;

import com.NearPro.NearPro.dto.UserDTO;
import com.NearPro.NearPro.entity.User;
import com.NearPro.NearPro.exception.NotFoundException;
import com.NearPro.NearPro.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    UserRepository userRepo;

    public UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setLocation(user.getLocation());
        return dto;
    }

    public List<UserDTO> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public UserDTO getUserById(int id) {
        User user = userRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "User not found with id: " + id));
        return convertToDTO(user);
    }

    public User updateUser(int id, User user) {
        userRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "User not found with id: " + id));
        user.setId(id);
        return userRepo.save(user);
    }

    public void deleteUser(int id) {
        userRepo.findById(id)
                .orElseThrow(() ->
                new NotFoundException(
                "User not found with id: " + id));
        userRepo.deleteById(id);
    }
}