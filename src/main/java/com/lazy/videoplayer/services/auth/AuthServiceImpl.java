package com.lazy.videoplayer.services.auth;

import com.lazy.videoplayer.dto.auth.AuthRequest;
import com.lazy.videoplayer.dto.auth.OAuthResponse;
import com.lazy.videoplayer.exception.AppException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Base64;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    @Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}")
    private String url;

    @Value("${backend.client_secret}")
    private String clientSecret;

    @Value("${backend.client_id}")
    private String clientId;

    @Override
    public OAuthResponse login(AuthRequest request) throws Exception {
        String credentials = Base64.getEncoder()
                .encodeToString((clientId + ":" + clientSecret).getBytes());

        WebClient webClient = WebClient.builder()
                .baseUrl(url)
                .defaultHeader("Authorization", "Basic " + credentials)
                .build();

        try {
            return webClient.post()
                    .uri("/oauth2/token")
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .bodyValue("grant_type=password&username=" + request.getEmail() + "&password=" + request.getPassword() + "&scope=openid&client_id=" + clientId + "&abc=def")
                    .retrieve()
                    .bodyToMono(OAuthResponse.class)
                    .block();

        } catch (WebClientResponseException e) {
            throw new AppException(e.getMessage());
        }

    }
}
