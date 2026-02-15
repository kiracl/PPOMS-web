package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.SysUser;

public interface ISysUserService extends IService<SysUser> {
    
    SysUser getByUsername(String username);
    
    boolean saveUser(SysUser sysUser);
    
    boolean updateUser(SysUser sysUser);
    
    SysUser getUserWithRoles(Long id);
}
