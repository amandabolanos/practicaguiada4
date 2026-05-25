package com.example.demo.mappers;

import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.dtos.UserDto;
import com.example.demo.dtos.UserRequestDto;
import com.example.demo.entities.User;
import com.example.demo.models.UserRequestModel;
import com.example.demo.models.UserResponseModel;



public class UserMapper {
    // Primer bloque de tu imagen: Convierte un solo objeto
    public UserDto toUserDto(User user) {
        if (user == null) {
            return null;
        }

       return new UserDto(
            user.getResourceId(),
            user.getName(),         
            user.getAge()     
        );
    }

    // Segundo bloque: Convierte una lista completa usando Streams API
    public List<UserDto> toUserDtoList(List<User> users) {
        if (users == null) {
            return null;
        }

        return users.stream()
                .map(this::toUserDto) // Usa el método de arriba para cada elemento
                .collect(Collectors.toList());
    }

    public UserResponseModel toUserResponseModel(UserDto userDto){
        if(userDto == null){
            return null;
        }

        return new UserResponseModel(userDto.name(), userDto.age());
    }

    public List<UserResponseModel> toUserResponseModelList(List<UserDto> usersDtos) {
        if (usersDtos == null) {
            return null;
        }

        return usersDtos.stream()
                .map(this::toUserResponseModel) // Usa el método de arriba para cada elemento
                .collect(Collectors.toList());
    }

    public UserRequestDto toUserRequestDto(UserRequestModel user){
        if(user == null){
            return null;

        }
        UserRequestDto userDto = new UserRequestDto();
        userDto.setName(user.name());
        userDto.setAge(user.age());
        
        return userDto;

    }
}
