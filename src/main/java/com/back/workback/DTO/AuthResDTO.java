package com.back.workback.DTO;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class AuthResDTO {
    private String accessToken;
    private String refreshToken;
    private String tokenType = "Bearer";

    public AuthResDTO() {
    }

    public AuthResDTO(String accessToken, String refreshToken) {
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
    }
}
