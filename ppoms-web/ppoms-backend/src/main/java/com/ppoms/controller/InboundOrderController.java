package com.ppoms.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.InboundOrder;
import com.ppoms.service.IInboundOrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/business/inbound-orders")
@RequiredArgsConstructor
public class InboundOrderController {

    private final IInboundOrderService inboundOrderService;

    @GetMapping("/page")
    public R<IPage<InboundOrder>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                       @RequestParam(defaultValue = "10") Integer pageSize,
                                       @RequestParam(required = false) String inboundNo,
                                       @RequestParam(required = false) String orderNo) {
        Page<InboundOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<InboundOrder> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(inboundNo), InboundOrder::getInboundNo, inboundNo);
        queryWrapper.like(StringUtils.hasText(orderNo), InboundOrder::getOrderNo, orderNo);
        queryWrapper.orderByDesc(InboundOrder::getCreateTime);
        return R.ok(inboundOrderService.page(page, queryWrapper));
    }

    @GetMapping("/{id}")
    public R<InboundOrder> getById(@PathVariable Long id) {
        return R.ok(inboundOrderService.getById(id));
    }

    @PostMapping
    public R<Boolean> save(@RequestBody InboundOrder inboundOrder) {
        return R.ok(inboundOrderService.save(inboundOrder));
    }

    @PutMapping
    public R<Boolean> update(@RequestBody InboundOrder inboundOrder) {
        return R.ok(inboundOrderService.updateById(inboundOrder));
    }

    @DeleteMapping("/{id}")
    public R<Boolean> remove(@PathVariable Long id) {
        return R.ok(inboundOrderService.removeById(id));
    }
}
