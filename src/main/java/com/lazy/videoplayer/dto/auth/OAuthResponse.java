package com.lazy.videoplayer.dto.auth;

import lombok.Data;

@Data
public class OAuthResponse {
    private String access_token;
    private String scope;
    private String token_type;
    private Integer expires_in;
}
