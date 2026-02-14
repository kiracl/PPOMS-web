package com.ppoms.controller;

import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ppoms.common.R;
import com.ppoms.entity.Orders;
import com.ppoms.service.IOrderService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/business/orders")
@RequiredArgsConstructor
public class OrderController {

    private final IOrderService orderService;

    @GetMapping("/page")
    public R<IPage<Orders>> page(@RequestParam(defaultValue = "1") Integer pageNum,
                                 @RequestParam(defaultValue = "10") Integer pageSize,
                                 @RequestParam(required = false) String number) {
        Page<Orders> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Orders> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(StringUtils.hasText(number), Orders::getNumber, number);
        queryWrapper.orderByDesc(Orders::getCreatedAt);
        return R.ok(orderService.page(page, queryWrapper));
    }

    @GetMapping("/{number}")
    public R<Orders> getByNumber(@PathVariable String number) {
        return R.ok(orderService.getWithDetails(number));
    }

    @DeleteMapping("/{number}")
    public R<Boolean> remove(@PathVariable String number) {
        return R.ok(orderService.removeWithDetails(number));
    }

    @PostMapping("/generate/{planId}")
    public R<Void> generateFromPlan(@PathVariable Long planId) {
        orderService.generateFromPlan(planId);
        return R.ok();
    }

    @GetMapping("/export")
    public void export(HttpServletResponse response) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode("Orders", StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
        
        List<Orders> list = orderService.list();
        EasyExcel.write(response.getOutputStream(), Orders.class).sheet("Orders").doWrite(list);
    }
}
