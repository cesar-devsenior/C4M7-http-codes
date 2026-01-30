package com.devsenior.cdiaz.httpcode.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.devsenior.cdiaz.httpcode.dto.UserDto;
import com.devsenior.cdiaz.httpcode.dto.UserRequest;
import com.devsenior.cdiaz.httpcode.exception.UserNotFoundException;
import com.devsenior.cdiaz.httpcode.mapper.UserMapper;
import com.devsenior.cdiaz.httpcode.repository.UserRepository;

@Primary
@Service
public class DbUserService implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public DbUserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
            .map(userMapper::toDto)
            .toList();
    }

    @Override
    public UserDto getByUsername(String username) {
        return userRepository.findById(username)
                .map(userMapper::toDto)
                .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public UserDto getByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(userMapper::toDto)
                .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public UserDto create(UserRequest user) {
        var entity = userMapper.toEntity(user);
        entity.setPassword(passwordEncoder.encode(entity.getPassword()));
        entity.setHireDate(LocalDate.now());
        entity.setActive(true);

        entity = userRepository.save(entity);

        return userMapper.toDto(entity);
    }

    @Override
    public void delete(String username) {
        userRepository.deleteById(username);
    }

    @Override
    public UserDto update(String username, UserRequest user) {
        var entity = userRepository.findById(username)
            .orElseThrow(() -> new UserNotFoundException());

        entity.setPassword(passwordEncoder.encode(user.getPassword()));
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());

        entity = userRepository.save(entity);

        return userMapper.toDto(entity);
    }
    
}
