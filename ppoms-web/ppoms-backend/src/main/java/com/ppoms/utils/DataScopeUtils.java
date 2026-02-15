package com.ppoms.utils;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.ppoms.entity.SysRole;
import com.ppoms.entity.model.LoginUser;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.function.Consumer;

/**
 * Data Scope Utility
 */
public class DataScopeUtils {

    /**
     * Data Scope Types
     */
    public static final String DATA_SCOPE_ALL = "1";
    public static final String DATA_SCOPE_DEPT = "2";
    public static final String DATA_SCOPE_SELF = "3";

    /**
     * Apply data scope filtering
     *
     * @param queryWrapper The query wrapper to add conditions to
     * @param deptIdFunc   Function to get the department ID column (e.g. PurchasePlan::getDeptId)
     * @param createByFunc Function to get the create by column (e.g. PurchasePlan::getCreateBy)
     * @param <T>          Entity Type
     */
    public static <T> void applyDataScope(LambdaQueryWrapper<T> queryWrapper,
                                          com.baomidou.mybatisplus.core.toolkit.support.SFunction<T, ?> deptIdFunc,
                                          com.baomidou.mybatisplus.core.toolkit.support.SFunction<T, ?> createByFunc) {
        applyDataScope(queryWrapper, deptIdFunc, createByFunc, null);
    }

    /**
     * Apply data scope filtering with status condition
     */
    public static <T> void applyDataScope(LambdaQueryWrapper<T> queryWrapper,
                                          com.baomidou.mybatisplus.core.toolkit.support.SFunction<T, ?> deptIdFunc,
                                          com.baomidou.mybatisplus.core.toolkit.support.SFunction<T, ?> createByFunc,
                                          com.baomidou.mybatisplus.core.toolkit.support.SFunction<T, ?> statusFunc) {
        LoginUser loginUser = getLoginUser();
        if (loginUser == null) {
            return;
        }
        
        // Admin (ID=1) has all permissions
        if (loginUser.getSysUser().getId() == 1L) {
            // Even admin should respect the status visibility rule for others' data
            if (statusFunc != null) {
                queryWrapper.and(wrapper -> 
                    wrapper.ne(statusFunc, "0") // Not Draft
                           .or()
                           .eq(createByFunc, loginUser.getUsername()) // OR Own Drafts
                );
            }
            return;
        }

        List<SysRole> roles = loginUser.getRoles();
        if (CollectionUtils.isEmpty(roles)) {
            // No roles, restrict to self
            queryWrapper.eq(createByFunc, loginUser.getUsername());
            return;
        }

        // Determine effective scope (take the widest)
        // 1: All > 2: Dept > 3: Self (or null/other = Self)
        boolean hasAllScope = false;
        boolean hasDeptScope = false;
        
        for (SysRole role : roles) {
            String scope = role.getDataScope();
            // Default to self if null
            if (scope == null) scope = DATA_SCOPE_SELF;
            
            if (DATA_SCOPE_ALL.equals(scope)) {
                hasAllScope = true;
                break;
            } else if (DATA_SCOPE_DEPT.equals(scope)) {
                hasDeptScope = true;
            }
        }

        if (hasAllScope) {
            // All data scope: see submitted data OR own drafts
            if (statusFunc != null) {
                queryWrapper.and(wrapper -> 
                    wrapper.ne(statusFunc, "0") // Not Draft
                           .or()
                           .eq(createByFunc, loginUser.getUsername()) // OR Own Drafts (implied own data)
                );
            }
            return;
        } else if (hasDeptScope) {
            // Dept scope: see dept submitted data OR own drafts
            Long deptId = loginUser.getSysUser().getDeptId();
            if (deptId != null) {
                if (statusFunc != null) {
                    queryWrapper.and(wrapper -> 
                        wrapper.eq(deptIdFunc, deptId).ne(statusFunc, "0") // Dept Submitted
                               .or()
                               .eq(createByFunc, loginUser.getUsername()) // OR Own Data (Drafts included)
                    );
                } else {
                    queryWrapper.eq(deptIdFunc, deptId);
                }
            } else {
                // User has no dept, fallback to self
                queryWrapper.eq(createByFunc, loginUser.getUsername());
            }
        } else {
            // Self only
            queryWrapper.eq(createByFunc, loginUser.getUsername());
        }
    }

    private static LoginUser getLoginUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication != null && authentication.getPrincipal() instanceof LoginUser) {
                return (LoginUser) authentication.getPrincipal();
            }
        } catch (Exception e) {
            // ignore
        }
        return null;
    }
}
