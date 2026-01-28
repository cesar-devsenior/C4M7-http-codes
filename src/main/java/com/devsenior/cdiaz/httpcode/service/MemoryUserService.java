package com.devsenior.cdiaz.httpcode.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.cdiaz.httpcode.dto.UserDto;
import com.devsenior.cdiaz.httpcode.dto.UserRequest;
import com.devsenior.cdiaz.httpcode.exception.AlreadyExistException;
import com.devsenior.cdiaz.httpcode.exception.MissingValuesException;
import com.devsenior.cdiaz.httpcode.exception.UserNotFoundException;

@Service
public class MemoryUserService implements UserService {

    private List<UserDto> list = new ArrayList<>();

    @Override
    public List<UserDto> getAll() {
        return list;
    }

    @Override
    public UserDto getByUsername(String username) {
        return list.stream()
                .filter(u -> u.getUserName().equals(username))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    public UserDto getByEmail(String email) {
        return list.stream()
                .filter(u -> u.getEmail().equals(email))
                .findFirst()
                .orElseThrow(() -> new UserNotFoundException(
                        "No fue encontrado ningun usuario con el email dado"));
    }

    @Override
    public UserDto create(UserRequest user) {
        // Validar el username no existe
        if (user.getUserName() == null || user.getUserName().isBlank()) {
            throw new MissingValuesException("El nombre de usuario no fue dado");
        }
        try {
            getByUsername(user.getUserName());
            throw new AlreadyExistException("Ya existe un usuario con el username dado");
        } catch (UserNotFoundException e) {
            // Está bien
        }

        // Validar el email no existe
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new MissingValuesException("El correo electronico no fue dado");
        }
        try {
            getByEmail(user.getEmail());
            throw new AlreadyExistException("Ya existe un usuario con el email dado");
        } catch (UserNotFoundException e) {
            // Está bien
        }

        var newUser = new UserDto();
        newUser.setName(user.getName());
        newUser.setUserName(user.getUserName());
        newUser.setEmail(user.getEmail());
        newUser.setPassword(user.getPassword());
        newUser.setHireDate(LocalDate.now());
        newUser.setActive(true);

        System.out.println(newUser);
        list.add(newUser);

        return newUser;
    }

    @Override
    public UserDto update(String username, UserRequest user) {

        var updatedUser = getByUsername(username);
        updatedUser.setName(user.getName());
        updatedUser.setUserName(user.getUserName());
        updatedUser.setEmail(user.getEmail());
        updatedUser.setPassword(user.getPassword());

        return updatedUser;
    }

    @Override
    public void delete(String username) {
        var existing = getByUsername(username);

        list.remove(existing);
    }

}
