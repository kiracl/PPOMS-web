package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.SysRole;
import com.ppoms.service.ISysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/roles")
@RequiredArgsConstructor
public class SysRoleController {

    private final ISysRoleService sysRoleService;

    @GetMapping("/page")
    public R<IPage<SysRole>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                  @RequestParam(defaultValue = "10") Integer pageSize,
                                  @RequestParam(required = false) String roleName) {
        Page<SysRole> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(roleName), SysRole::getRoleName, roleName);
        queryWrapper.orderByDesc(SysRole::getCreateTime);
        return R.ok(sysRoleService.page(page, queryWrapper));
    }

    @GetMapping("/list")
    public R<List<SysRole>> list() {
        return R.ok(sysRoleService.list());
    }

    @PostMapping
    public R<Boolean> save(@RequestBody SysRole sysRole) {
        return R.ok(sysRoleService.save(sysRole));
    }

    @PutMapping
    public R<Boolean> update(@RequestBody SysRole sysRole) {
        return R.ok(sysRoleService.updateById(sysRole));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(sysRoleService.removeById(id));
    }

    @GetMapping("/{roleId}/menus")
    public R<List<Long>> getRoleMenus(@PathVariable Long roleId) {
        return R.ok(sysRoleService.getMenuIdsByRoleId(roleId));
    }

    @PostMapping("/{roleId}/menus")
    public R<Void> saveRoleMenus(@PathVariable Long roleId, @RequestBody List<Long> menuIds) {
        sysRoleService.saveRoleMenu(roleId, menuIds);
        return R.ok();
    }
}
