package com.devsenior.cdiaz.httpcode.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.cdiaz.httpcode.dto.UserDto;
import com.devsenior.cdiaz.httpcode.dto.UserRequest;
import com.devsenior.cdiaz.httpcode.service.UserService;

import jakarta.validation.Valid;

// RESTful -> recurso: GET consultar, POST crear, PUT actualizar todo, PATCH actualizar parcial, DELETE borrar
//              POST recurso
//              PUT recurso/id
//              DELETE recurso/id

// POST /auth/login 200
// POST /auth/register 201

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // public UserController(@Qualifier("dbUserService") UserService userService) {
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{username}")
    public UserDto getByUsername(@PathVariable String username) {
        return userService.getByUsername(username);
    }

    @GetMapping("/email")
    public UserDto getByEmail(@RequestParam String email) {
        return userService.getByEmail(email);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserDto register(@Valid @RequestBody UserRequest user) {
        return userService.create(user);
    }

    @PutMapping("/{username}")
    public UserDto update(@PathVariable String username, @RequestBody UserRequest user) {
        return userService.update(username, user);
    }

    @PatchMapping("/{username}/password")
    public void passwordUpdate(@PathVariable String username, @RequestBody String newPassword) {}
    
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{username}")
    public void delete(@PathVariable String username){
        userService.delete(username);
    }
    
    
}
