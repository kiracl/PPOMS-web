package com.ppoms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.SysRole;
import com.ppoms.entity.SysUser;
import com.ppoms.entity.SysUserRole;
import com.ppoms.mapper.SysRoleMapper;
import com.ppoms.mapper.SysUserMapper;
import com.ppoms.mapper.SysUserRoleMapper;
import com.ppoms.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements ISysUserService {
    
    private final SysUserRoleMapper sysUserRoleMapper;
    private final SysRoleMapper sysRoleMapper;

    @Override
    public SysUser getByUsername(String username) {
        return this.getOne(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveUser(SysUser sysUser) {
        // Save user
        boolean success = this.save(sysUser);
        if (success && !CollectionUtils.isEmpty(sysUser.getRoleIds())) {
            // Save roles
            saveUserRoles(sysUser.getId(), sysUser.getRoleIds());
        }
        return success;
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateUser(SysUser sysUser) {
        // Update user
        boolean success = this.updateById(sysUser);
        if (success) {
            // Delete existing roles
            sysUserRoleMapper.delete(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, sysUser.getId()));
            
            // Save new roles
            if (!CollectionUtils.isEmpty(sysUser.getRoleIds())) {
                saveUserRoles(sysUser.getId(), sysUser.getRoleIds());
            }
        }
        return success;
    }
    
    @Override
    public SysUser getUserWithRoles(Long id) {
        SysUser user = this.getById(id);
        if (user != null) {
            List<SysRole> roles = sysRoleMapper.selectRolesByUserId(id);
            if (!CollectionUtils.isEmpty(roles)) {
                user.setRoleIds(roles.stream().map(SysRole::getId).collect(Collectors.toList()));
            }
        }
        return user;
    }
    
    private void saveUserRoles(Long userId, List<Long> roleIds) {
        for (Long roleId : roleIds) {
            SysUserRole userRole = new SysUserRole();
            userRole.setUserId(userId);
            userRole.setRoleId(roleId);
            sysUserRoleMapper.insert(userRole);
        }
    }
}
