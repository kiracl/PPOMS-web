package com.ppoms.controller;

import com.ppoms.common.R;
import com.ppoms.entity.SysMenu;
import com.ppoms.entity.model.LoginUser;
import com.ppoms.service.ISysMenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/menus")
@RequiredArgsConstructor
public class SysMenuController {

    private final ISysMenuService sysMenuService;

    @GetMapping("/tree")
    public R<List<SysMenu>> tree() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        LoginUser loginUser = (LoginUser) authentication.getPrincipal();
        return R.ok(sysMenuService.getTreeByUserId(loginUser.getSysUser().getId()));
    }

    @PostMapping
    public R<Boolean> save(@RequestBody SysMenu sysMenu) {
        return R.ok(sysMenuService.save(sysMenu));
    }

    @PutMapping
    public R<Boolean> update(@RequestBody SysMenu sysMenu) {
        return R.ok(sysMenuService.updateById(sysMenu));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(sysMenuService.removeById(id));
    }
}
