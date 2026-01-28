package com.devsenior.cdiaz.httpcode.service;

import java.util.List;

import com.devsenior.cdiaz.httpcode.dto.UserDto;
import com.devsenior.cdiaz.httpcode.dto.UserRequest;

public interface UserService {
    List<UserDto> getAll();

    UserDto getByUsername(String username);
    
    UserDto getByEmail(String email);

    UserDto create(UserRequest user);

    void delete(String username);

    UserDto update(String username, UserRequest user);
}
