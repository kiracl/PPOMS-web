package com.ppoms.service.impl;

import com.ppoms.entity.SysDept;
import com.ppoms.entity.SysRole;
import com.ppoms.entity.SysUser;
import com.ppoms.entity.model.LoginUser;
import com.ppoms.mapper.SysMenuMapper;
import com.ppoms.mapper.SysRoleMapper;
import com.ppoms.service.ISysDeptService;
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
    private final ISysDeptService sysDeptService;
    private final SysMenuMapper sysMenuMapper;
    private final SysRoleMapper sysRoleMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = sysUserService.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }
        
        // Fill deptName
        if (user.getDeptId() != null) {
            SysDept dept = sysDeptService.getById(user.getDeptId());
            if (dept != null) {
                user.setDeptName(dept.getDeptName());
            }
        }
        
        // Load permissions
        List<String> perms = sysMenuMapper.selectPermsByUserId(user.getId());
        
        // Load roles
        List<SysRole> roles = sysRoleMapper.selectRolesByUserId(user.getId());
        
        return new LoginUser(user, perms, roles);
    }
}
