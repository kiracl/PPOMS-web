package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.PurchasePlan;

public interface IPurchasePlanService extends IService<PurchasePlan> {
    boolean saveWithItems(PurchasePlan purchasePlan);
    boolean updateWithItems(PurchasePlan purchasePlan);
    PurchasePlan getWithItems(Long id);
    boolean removeWithItems(Long id);
}
