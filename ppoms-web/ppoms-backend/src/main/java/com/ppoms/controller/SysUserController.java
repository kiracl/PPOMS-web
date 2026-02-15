package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.SysDept;
import com.ppoms.entity.SysUser;
import com.ppoms.service.ISysDeptService;
import com.ppoms.service.ISysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/system/users")
@RequiredArgsConstructor
public class SysUserController {

    private final ISysUserService sysUserService;
    private final ISysDeptService sysDeptService;
    private final PasswordEncoder passwordEncoder;

    /**
     * 分页查询用户列表
     */
    @GetMapping("/page")
    public R<IPage<SysUser>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                  @RequestParam(defaultValue = "10") Integer pageSize,
                                  @RequestParam(required = false) String username) {
        Page<SysUser> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(username), SysUser::getUsername, username);
        queryWrapper.orderByDesc(SysUser::getCreateTime);
        IPage<SysUser> result = sysUserService.page(page, queryWrapper);
        
        // Fill deptName
        List<SysUser> records = result.getRecords();
        if (!records.isEmpty()) {
            List<Long> deptIds = records.stream()
                    .map(SysUser::getDeptId)
                    .filter(id -> id != null)
                    .distinct()
                    .collect(Collectors.toList());
            
            if (!deptIds.isEmpty()) {
                List<SysDept> depts = sysDeptService.listByIds(deptIds);
                Map<Long, String> deptMap = depts.stream()
                        .collect(Collectors.toMap(SysDept::getId, SysDept::getDeptName));
                
                for (SysUser user : records) {
                    if (user.getDeptId() != null) {
                        user.setDeptName(deptMap.get(user.getDeptId()));
                    }
                }
            }
        }
        
        return R.ok(result);
    }

    /**
     * 获取用户详情
     */
    @GetMapping("/{id}")
    public R<SysUser> getById(@PathVariable Long id) {
        return R.ok(sysUserService.getUserWithRoles(id));
    }

    /**
     * 新增用户
     */
    @PostMapping
    public R<Boolean> save(@RequestBody SysUser sysUser) {
        // 默认密码 123456
        sysUser.setPassword(passwordEncoder.encode("123456"));
        return R.ok(sysUserService.saveUser(sysUser));
    }

    /**
     * 修改用户
     */
    @PutMapping
    public R<Boolean> update(@RequestBody SysUser sysUser) {
        // 不允许修改密码
        sysUser.setPassword(null); 
        return R.ok(sysUserService.updateUser(sysUser));
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(sysUserService.removeById(id));
    }

    /**
     * 重置密码
     */
    @PutMapping("/reset-pwd")
    public R<Boolean> resetPwd(@RequestBody SysUser sysUser) {
        if (sysUser.getId() == null) {
            return R.fail("User ID cannot be null");
        }
        SysUser user = new SysUser();
        user.setId(sysUser.getId());
        user.setPassword(passwordEncoder.encode("123456"));
        return R.ok(sysUserService.updateById(user));
    }
}
