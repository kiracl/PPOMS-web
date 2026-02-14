package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.InboundOrder;
import com.ppoms.mapper.InboundOrderMapper;
import com.ppoms.service.IInboundOrderService;
import org.springframework.stereotype.Service;

@Service
public class InboundOrderServiceImpl extends ServiceImpl<InboundOrderMapper, InboundOrder> implements IInboundOrderService {
}
