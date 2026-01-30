package com.devsenior.cdiaz.httpcode.mapper;

import org.springframework.stereotype.Component;

import com.devsenior.cdiaz.httpcode.dto.UserDto;
import com.devsenior.cdiaz.httpcode.dto.UserRequest;
import com.devsenior.cdiaz.httpcode.entity.UserEntity;

@Component
public class UserMapper {
    
    public UserDto toDto(UserEntity user){
        var userDto = new UserDto();
        userDto.setUserName(user.getUserName());
        userDto.setPassword(user.getPassword());
        userDto.setEmail(user.getEmail());
        userDto.setName(user.getName());
        userDto.setHireDate(user.getHireDate());
        userDto.setActive(user.getActive());
        userDto.setRoles(user.getRoles());
        return userDto;
    }

    public UserEntity toEntity(UserRequest userDto) {
        var user = new UserEntity();
        user.setUserName(userDto.getUserName());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        user.setName(userDto.getName());
        user.setRoles(userDto.getRoles());
        return user;
    }
}
