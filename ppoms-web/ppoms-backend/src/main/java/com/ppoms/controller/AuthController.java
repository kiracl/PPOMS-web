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
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
        String username = authentication.getName();
        // In real app, fetch roles/perms from DB
        Map<String, Object> data = new HashMap<>();
        data.put("user", new HashMap<String, Object>() {{
            put("username", username);
            put("avatar", "https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif");
        }});
        data.put("roles", new String[]{"admin"});
        data.put("permissions", new String[]{"*:*:*"});
        return R.ok(data);
    }

    @PostMapping("/logout")
    public R<Void> logout() {
        SecurityContextHolder.clearContext();
        return R.ok();
    }
}
