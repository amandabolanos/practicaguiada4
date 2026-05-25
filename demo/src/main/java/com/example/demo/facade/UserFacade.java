package com.example.demo.facade;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.dtos.UserDto;
import com.example.demo.dtos.UserRequestDto;
import com.example.demo.mappers.UserMapper;
import com.example.demo.services.IUserService;


public class UserFacade implements IUserFacade{
    @Autowired // Inyecta el servicio de productos
    private IUserService userService;

    @Autowired // Inyecta el convertidor de entidades a DTO
    private UserMapper userMapper;

    @Override
    public List<UserDto> getAll() {
       return userMapper.toUserDtoList(userService.getAll());
    }

    @Override
    public UserDto addUser(UserRequestDto userDto) {
         var entity = userService.addUser(userDto);
        return userMapper.toUserDto(entity);
    }

    @Override
    public UserDto updateUser(UUID resourceId, UserRequestDto userDto) {
        var entity = userService.updateUser(resourceId, userDto);
        return userMapper.toUserDto(entity);
    }
    
}
