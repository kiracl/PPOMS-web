package com.ppoms.service.impl;

import com.ppoms.entity.SysUser;
import com.ppoms.entity.model.LoginUser;
import com.ppoms.mapper.SysMenuMapper;
import com.ppoms.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final ISysUserService sysUserService;
    private final SysMenuMapper sysMenuMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = sysUserService.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
        
        // Load permissions
        List<String> perms = sysMenuMapper.selectPermsByUserId(user.getId());
        
        return new LoginUser(user, perms);
    }
}
