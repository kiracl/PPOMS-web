package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.Orders;

public interface IOrderService extends IService<Orders> {
    boolean saveWithDetails(Orders order);
    Orders getWithDetails(String number);
    boolean removeWithDetails(String number);
    void generateFromPlan(Long planId);
}
