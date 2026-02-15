package com.ppoms.controller;

import com.ppoms.common.R;
import com.ppoms.entity.dto.LoginBody;
import com.ppoms.entity.model.LoginUser;
import com.ppoms.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public R<Map<String, String>> login(@RequestBody LoginBody loginBody) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginBody.getUsername(), loginBody.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        String token = jwtUtils.generateToken(loginUser.getUsername(), loginUser.getSysUser().getId());
        
        Map<String, String> result = new HashMap<>();
        result.put("token", token);
        return R.ok(result);
    }

    @GetMapping("/user-info")
    public R<Map<String, Object>> userInfo() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        
        Map<String, Object> data = new HashMap<>();
        
        // Return full user info (without password)
        loginUser.getSysUser().setPassword(null);
        data.put("user", loginUser.getSysUser());
        
        // Return roles
        data.put("roles", loginUser.getRoles());
        
        // Return permissions
        data.put("permissions", loginUser.getPermissions());
        
        return R.ok(data);
    }

    @PostMapping("/logout")
    public R<Void> logout() {
        SecurityContextHolder.clearContext();
        return R.ok();
    }
}
