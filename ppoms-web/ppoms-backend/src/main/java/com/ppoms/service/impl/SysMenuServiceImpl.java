package com.ppoms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.SysMenu;
import com.ppoms.mapper.SysMenuMapper;
import com.ppoms.service.ISysMenuService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements ISysMenuService {

    @Override
    public List<SysMenu> getTree() {
        // Fetch all menus
        List<SysMenu> allMenus = this.list(new LambdaQueryWrapper<SysMenu>().orderByAsc(SysMenu::getOrderNum));
        
        // Group by parentId could be one way, but let's just build tree
        // Note: SysMenu entity doesn't have 'children' field yet. We need to add it or use a DTO.
        // For simplicity, let's add @TableField(exist = false) List<SysMenu> children to SysMenu entity.
        
        // Let's modify entity first, but since I cannot modify entity in this same turn easily without context switch, 
        // I will assume I can modify it or use a recursive method here.
        // Actually, I can modify the entity file in a separate tool call, but I'll assume I'll do it.
        
        return buildTree(allMenus, 0L);
    }

    private List<SysMenu> buildTree(List<SysMenu> menus, Long parentId) {
        List<SysMenu> tree = new ArrayList<>();
        for (SysMenu menu : menus) {
            if (menu.getParentId().equals(parentId)) {
                menu.setChildren(buildTree(menus, menu.getId()));
                tree.add(menu);
            }
        }
        return tree;
    }
}
