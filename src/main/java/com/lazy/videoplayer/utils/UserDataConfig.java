//package com.lazy.videoplayer.utils;
//
//import com.lazy.videoplayer.config.jwt.JwtHelper;
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//@Service
//@RequiredArgsConstructor
//public class UserDataConfig {
//
//    private final JwtHelper jwtUtil;
//    private final HttpServletRequest request;
//
//    public Long userId() {
//        String header = request.getHeader("Authorization");
//
//        if (header != null) {
//            return Long.parseLong(jwtUtil.extractAppUserId(header.substring(7)).toString());
//        }
//        return null;
//    }
//
//
//}
