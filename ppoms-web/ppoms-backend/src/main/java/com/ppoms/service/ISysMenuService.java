package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.SysMenu;

import java.util.List;

public interface ISysMenuService extends IService<SysMenu> {
    List<SysMenu> getTree();
    
    List<SysMenu> getTreeByUserId(Long userId);
}
