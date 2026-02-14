package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.PurchasePlan;
import com.ppoms.entity.PurchasePlanItem;
import com.ppoms.mapper.PurchasePlanItemMapper;
import com.ppoms.mapper.PurchasePlanMapper;
import com.ppoms.service.IPurchasePlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchasePlanServiceImpl extends ServiceImpl<PurchasePlanMapper, PurchasePlan> implements IPurchasePlanService {

    private final PurchasePlanItemMapper purchasePlanItemMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveWithItems(PurchasePlan purchasePlan) {
        boolean result = this.save(purchasePlan);
        if (result && purchasePlan.getItems() != null) {
            for (PurchasePlanItem item : purchasePlan.getItems()) {
                item.setPlanId(purchasePlan.getId());
                purchasePlanItemMapper.insert(item);
            }
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateWithItems(PurchasePlan purchasePlan) {
        boolean result = this.updateById(purchasePlan);
        if (result) {
            // Delete old items and insert new ones (simple strategy)
            purchasePlanItemMapper.deleteByPlanId(purchasePlan.getId());
            if (purchasePlan.getItems() != null) {
                for (PurchasePlanItem item : purchasePlan.getItems()) {
                    item.setPlanId(purchasePlan.getId());
                    purchasePlanItemMapper.insert(item);
                }
            }
        }
        return result;
    }

    @Override
    public PurchasePlan getWithItems(Long id) {
        PurchasePlan plan = this.getById(id);
        if (plan != null) {
            List<PurchasePlanItem> items = purchasePlanItemMapper.selectByPlanId(id);
            plan.setItems(items);
        }
        return plan;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeWithItems(Long id) {
        purchasePlanItemMapper.deleteByPlanId(id);
        return this.removeById(id);
    }
}
