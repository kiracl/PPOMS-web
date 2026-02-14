package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.Orders;
import com.ppoms.entity.OrderDetail;
import com.ppoms.entity.PurchasePlan;
import com.ppoms.entity.PurchasePlanItem;
import com.ppoms.mapper.OrderDetailMapper;
import com.ppoms.mapper.OrderMapper;
import com.ppoms.service.IOrderService;
import com.ppoms.service.IPurchasePlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Orders> implements IOrderService {

    private final OrderDetailMapper orderDetailMapper;
    private final IPurchasePlanService purchasePlanService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveWithDetails(Orders order) {
        boolean result = this.save(order);
        if (result && order.getDetails() != null) {
            for (OrderDetail detail : order.getDetails()) {
                detail.setOrderNumber(order.getNumber());
                orderDetailMapper.insert(detail);
            }
        }
        return result;
    }

    @Override
    public Orders getWithDetails(String number) {
        Orders order = this.getById(number);
        if (order != null) {
            List<OrderDetail> details = orderDetailMapper.selectByOrderNumber(number);
            order.setDetails(details);
        }
        return order;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeWithDetails(String number) {
        orderDetailMapper.deleteByOrderNumber(number);
        return this.removeById(number);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void generateFromPlan(Long planId) {
        PurchasePlan plan = purchasePlanService.getWithItems(planId);
        if (plan == null || plan.getItems() == null || plan.getItems().isEmpty()) {
            throw new RuntimeException("Plan not found or has no items");
        }

        // Simple generation logic: 1 Plan -> 1 Order
        Orders order = new Orders();
        String orderNo = "CG-" + plan.getPlanMonth() + "MPB-" + System.currentTimeMillis(); // Simplified number generation
        order.setNumber(orderNo);
        order.setYymm(plan.getPlanMonth());
        order.setCategory("MPB");
        order.setTaskName("Generated from Plan " + planId);
        order.setUnit(plan.getDepartment());
        order.setDate(LocalDate.now());
        order.setCreatedAt(LocalDateTime.now());
        
        this.save(order);

        int index = 1;
        for (PurchasePlanItem item : plan.getItems()) {
            OrderDetail detail = new OrderDetail();
            detail.setOrderNumber(orderNo);
            detail.setDetailNo(plan.getPlanMonth() + "MPB-" + index++);
            detail.setItemName(item.getItemName());
            detail.setSpecModel(item.getSpecModel());
            detail.setUnit(item.getUnit());
            detail.setPurchaseQty(item.getPlanQty());
            detail.setBudgetWan(item.getPlanBudget()); // Assuming unit consistency
            detail.setRemark(item.getRemarks());
            orderDetailMapper.insert(detail);
        }
        
        // Update plan status
        plan.setStatus("1"); // Submitted/Processed
        purchasePlanService.updateById(plan);
    }
}
