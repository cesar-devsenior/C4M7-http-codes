package com.devsenior.cdiaz.httpcode.dto;

import java.util.Set;

import com.devsenior.cdiaz.httpcode.entity.Role;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class UserRequest {
    @NotBlank(message = "El nombre de usuario es obligatorio")
    @JsonAlias({ "userName", "username" })
    @JsonProperty(value = "user_name", index = 0)
    private String userName;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "El formato de correo no es válido")
    private String email;

    @NotBlank(message = "La contraseña es obligatorio")
    private String password;

    @JsonAlias({ "nombre", "full_name" })
    private String name;

    @NotEmpty(message = "Los roles son obligatorios")
    private Set<Role> roles;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    public Set<Role> getRoles() {
        return roles;
    }

}
