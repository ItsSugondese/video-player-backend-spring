package com.lazy.videoplayer.dto.auth;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthRequest {
    @NotNull
    private String email;
    @NotNull
    private String password;
}
