package com.ppoms.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.ppoms.entity.Invoice;

public interface IInvoiceService extends IService<Invoice> {
    boolean saveWithItems(Invoice invoice);
    Invoice getWithItems(Long id);
    boolean removeWithItems(Long id);
}
