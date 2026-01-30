package com.devsenior.cdiaz.httpcode.dto;

import java.time.LocalDate;
import java.util.Set;

import com.devsenior.cdiaz.httpcode.entity.Role;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonFormat.Shape;

@JsonInclude(JsonInclude.Include.NON_NULL)
// @JsonIgnoreProperties({"active", "password"})
public class UserDto {
    @JsonProperty(value = "user_name", index = 0)
    private String userName;

    private String email;

    @JsonIgnore
    private String password;

    @JsonAlias({ "nombre", "full_name" })
    private String name;

    @JsonFormat(shape = Shape.STRING, pattern = "dd/MM/yyyy")
    @JsonProperty("hire_date")
    private LocalDate hireDate;

    private Boolean active;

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

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    @Override
    public String toString() {
        return "UserDto [userName=" + userName + ", email=" + email + ", password=" + password + ", name=" + name
                + ", hireDate=" + hireDate + ", active=" + active + "]";
    }

}
