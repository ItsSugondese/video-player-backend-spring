package com.lazy.videoplayer.controller.auth;

import com.lazy.videoplayer.constant.MessageConstants;
import com.lazy.videoplayer.constant.ModuleNameConstants;
import com.lazy.videoplayer.dto.auth.AuthRequest;
import com.lazy.videoplayer.generic.controller.BaseController;
import com.lazy.videoplayer.pojo.GlobalApiResponse;
import com.lazy.videoplayer.services.auth.AuthService;
import com.lazy.videoplayer.utils.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/auth")
@Slf4j
@RestController
@Tag(name = ModuleNameConstants.AUTH)
@RequiredArgsConstructor
public class AuthController extends BaseController {

    private final AuthService authService;
    @PostMapping("/login")
    @Operation(summary = "Use this api login")
    public ResponseEntity<GlobalApiResponse> saveAuth(@RequestBody @Valid AuthRequest authRequest, HttpServletRequest httpRequest, HttpServletResponse httpResponse) throws Exception {
        return ResponseEntity.ok(successResponse(customMessageSource.get(MessageConstants.CRUD_SAVE, moduleName),
                authService.login(authRequest)));
    }


    @GetMapping
    public String getPrincipal() {
        return SecurityUtil.getClaim("abc");
    }
}
