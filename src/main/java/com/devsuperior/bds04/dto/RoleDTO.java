package com.devsuperior.bds04.dto;

import com.devsuperior.bds04.entities.Role;

public class RoleDTO {

    private Long id;
    private String authority;

    public RoleDTO(){}

    public RoleDTO(Role role){
        id = role.getId();
        authority = role.getAuthority();
    }

    public RoleDTO(Long id, String authority){
        this.id = id;
        this.authority = authority;
    }

    public Long getId() {
        return id;
    }

    public String getAuthority() {
        return authority;
    }
}
