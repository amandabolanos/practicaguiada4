package com.example.demo.services;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.dtos.UserRequestDto;
import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;

public class UserService implements IUserService{

     @Autowired // Inyecta automáticamente el repositorio que creamos antes
    private UserRepository userRepository;

    @Override
    public List<User> getAll() {
         return userRepository.getAll();
    }

    @Override
    public User addUser(UserRequestDto userDto) {
        var user = User
                        .builder()
                        .name(userDto.getName())
                        .age(userDto.getAge())
                        .resourceId(UUID.randomUUID())
                        .build();
        return userRepository.addUser(user);
        

    }

    @Override
    public User updateUser(UUID resourceId, UserRequestDto userDto) {
        var user = userRepository.findByResourceId(resourceId)
               .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        user.setName(userDto.getName());
        user.setAge(userDto.getAge());
        return userRepository.updateUser(user);
    }
    
}
