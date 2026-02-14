package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.SysRole;

import java.util.List;

public interface ISysRoleService extends IService<SysRole> {
    void saveRoleMenu(Long roleId, List<Long> menuIds);
    List<Long> getMenuIdsByRoleId(Long roleId);
}
