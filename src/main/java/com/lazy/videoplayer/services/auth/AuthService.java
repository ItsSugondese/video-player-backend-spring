package com.lazy.videoplayer.services.auth;

import com.lazy.videoplayer.dto.auth.AuthRequest;
import com.lazy.videoplayer.dto.auth.OAuthResponse;

public interface AuthService {

    OAuthResponse login(AuthRequest request) throws Exception;
}
