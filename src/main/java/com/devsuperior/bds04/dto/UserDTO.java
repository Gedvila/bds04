package com.devsuperior.bds04.dto;

import com.devsuperior.bds04.entities.User;
import jakarta.validation.constraints.NotBlank;

import java.util.HashSet;
import java.util.Set;

public class UserDTO {

    private Long id;
    private String username;
    private String password;
    private Set<RoleDTO> roles = new HashSet<>();

    public UserDTO(){}

    public UserDTO(Long id, String username, String password){
        this.id = id;
        this.username = username;
        this.password = password;
    }

    public UserDTO(User user){
        id = user.getId();
        username = user.getUsername();
        password = user.getPassword();
        user.getRoles().forEach(role -> this.roles.add(new RoleDTO(role)));
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Set<RoleDTO> getRoles() {
        return roles;
    }
}
