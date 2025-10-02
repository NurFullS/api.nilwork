package com.back.workback.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class AuthReqDTO {
    private String email;
    private String username;
    private String password;

    public AuthReqDTO() {}

    public AuthReqDTO(String email, String username, String password) {
        this.email = email;
        this.username = username;
        this.password = password;
    }
}
