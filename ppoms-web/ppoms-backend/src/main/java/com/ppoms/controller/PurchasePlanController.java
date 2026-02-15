package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.PurchasePlan;
import com.ppoms.service.IPurchasePlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import com.ppoms.utils.DataScopeUtils;

@RestController
@RequestMapping("/api/business/purchase-plans")
@RequiredArgsConstructor
public class PurchasePlanController {

    private final IPurchasePlanService purchasePlanService;

    @GetMapping("/page")
    public R<IPage<PurchasePlan>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize,
                                       @RequestParam(required = false) String taskName,
                                       @RequestParam(required = false) String planMonth,
                                       @RequestParam(required = false) Long deptId) {
        Page<PurchasePlan> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<PurchasePlan> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(taskName), PurchasePlan::getTaskName, taskName);
        queryWrapper.eq(StringUtils.hasText(planMonth), PurchasePlan::getPlanMonth, planMonth);
        queryWrapper.eq(deptId != null, PurchasePlan::getDeptId, deptId);
        
        // Apply Data Scope
        DataScopeUtils.applyDataScope(queryWrapper, PurchasePlan::getDeptId, PurchasePlan::getCreateBy, PurchasePlan::getStatus);
        
        queryWrapper.orderByDesc(PurchasePlan::getCreateTime);
        return R.ok(purchasePlanService.page(page, queryWrapper));
    }

    @GetMapping("/{id}")
    public R<PurchasePlan> getById(@PathVariable Long id) {
        return R.ok(purchasePlanService.getWithItems(id));
    }

    @PostMapping
    public R<Boolean> save(@RequestBody PurchasePlan purchasePlan) {
        return R.ok(purchasePlanService.saveWithItems(purchasePlan));
    }

    @PutMapping
    public R<Boolean> update(@RequestBody PurchasePlan purchasePlan) {
        return R.ok(purchasePlanService.updateWithItems(purchasePlan));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(purchasePlanService.removeWithItems(id));
    }
}
