package org.backendauthenticationrbac.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.backendauthenticationrbac.entity.Role;

@Data
public class RegisterRequest {

    private String name;
    private String email;
    private String password;
    private Role role;

}
