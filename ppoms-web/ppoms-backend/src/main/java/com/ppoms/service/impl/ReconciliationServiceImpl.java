package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.Reconciliation;
import com.ppoms.mapper.ReconciliationMapper;
import com.ppoms.service.IReconciliationService;
import org.springframework.stereotype.Service;

@Service
public class ReconciliationServiceImpl extends ServiceImpl<ReconciliationMapper, Reconciliation> implements IReconciliationService {
}
