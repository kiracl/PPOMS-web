package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.Supplier;
import com.ppoms.service.ISupplierService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/business/suppliers")
@RequiredArgsConstructor
public class SupplierController {

    private final ISupplierService supplierService;

    @GetMapping("/page")
    public R<IPage<Supplier>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                   @RequestParam(defaultValue = "10") Integer pageSize,
                                   @RequestParam(required = false) String name) {
        Page<Supplier> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Supplier> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(name), Supplier::getName, name);
        queryWrapper.orderByDesc(Supplier::getCreateTime);
        return R.ok(supplierService.page(page, queryWrapper));
    }

    @GetMapping("/list")
    public R<List<Supplier>> list() {
        return R.ok(supplierService.list());
    }

    @PostMapping
    public R<Boolean> save(@RequestBody Supplier supplier) {
        return R.ok(supplierService.save(supplier));
    }

    @PutMapping
    public R<Boolean> update(@RequestBody Supplier supplier) {
        return R.ok(supplierService.updateById(supplier));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(supplierService.removeById(id));
    }
}
