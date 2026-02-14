package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.Reconciliation;
import com.ppoms.service.IReconciliationService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/business/reconciliations")
@RequiredArgsConstructor
public class ReconciliationController {

    private final IReconciliationService reconciliationService;

    @GetMapping("/page")
    public R<IPage<Reconciliation>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                         @RequestParam(defaultValue = "10") Integer pageSize,
                                         @RequestParam(required = false) String reconciliationNo) {
        Page<Reconciliation> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Reconciliation> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(reconciliationNo), Reconciliation::getReconciliationNo, reconciliationNo);
        queryWrapper.orderByDesc(Reconciliation::getCreateTime);
        return R.ok(reconciliationService.page(page, queryWrapper));
    }

    @PostMapping
    public R<Boolean> save(@RequestBody Reconciliation reconciliation) {
        return R.ok(reconciliationService.save(reconciliation));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(reconciliationService.removeById(id));
    }
}
