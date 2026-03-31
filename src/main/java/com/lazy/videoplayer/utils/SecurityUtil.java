package com.lazy.videoplayer.utils;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;

import java.util.Map;

/**
 * Author: Gaurav Basyal
 */

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

public class SecurityUtil {

    public static Authentication getAuthentication() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new OAuth2AuthenticationException("No authentication found");
        }
        return auth;
    }

    public static Map<String, Object> getClaims() {
        Authentication auth = getAuthentication();

        if (auth instanceof JwtAuthenticationToken jwtAuth) {
            return jwtAuth.getToken().getClaims();
        }

        return Map.of();
    }

    public static String getClaim(String key) {
        Object value = getClaims().get(key);
        return value != null ? value.toString() : null;
    }
}