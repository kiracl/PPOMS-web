package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.Invoice;
import com.ppoms.service.IInvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/business/invoices")
@RequiredArgsConstructor
public class InvoiceController {

    private final IInvoiceService invoiceService;

    @GetMapping("/page")
    public R<IPage<Invoice>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                  @RequestParam(defaultValue = "10") Integer pageSize,
                                  @RequestParam(required = false) String invoiceNumber,
                                  @RequestParam(required = false) String sellerName) {
        Page<Invoice> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Invoice> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(invoiceNumber), Invoice::getInvoiceNumber, invoiceNumber);
        queryWrapper.like(StringUtils.hasText(sellerName), Invoice::getSellerName, sellerName);
        queryWrapper.orderByDesc(Invoice::getCreateTime);
        return R.ok(invoiceService.page(page, queryWrapper));
    }

    @GetMapping("/{id}")
    public R<Invoice> getById(@PathVariable Long id) {
        return R.ok(invoiceService.getWithItems(id));
    }

    @PostMapping
    public R<Boolean> save(@RequestBody Invoice invoice) {
        return R.ok(invoiceService.saveWithItems(invoice));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(invoiceService.removeWithItems(id));
    }
}
