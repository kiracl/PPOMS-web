package com.ppoms.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ppoms.entity.Invoice;
import com.ppoms.entity.InvoiceItem;
import com.ppoms.mapper.InvoiceItemMapper;
import com.ppoms.mapper.InvoiceMapper;
import com.ppoms.service.IInvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl extends ServiceImpl<InvoiceMapper, Invoice> implements IInvoiceService {

    private final InvoiceItemMapper invoiceItemMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean saveWithItems(Invoice invoice) {
        boolean result = this.save(invoice);
        if (result && invoice.getItems() != null) {
            for (InvoiceItem item : invoice.getItems()) {
                item.setInvoiceId(invoice.getId());
                invoiceItemMapper.insert(item);
            }
        }
        return result;
    }

    @Override
    public Invoice getWithItems(Long id) {
        Invoice invoice = this.getById(id);
        if (invoice != null) {
            List<InvoiceItem> items = invoiceItemMapper.selectByInvoiceId(id);
            invoice.setItems(items);
        }
        return invoice;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean removeWithItems(Long id) {
        invoiceItemMapper.deleteByInvoiceId(id);
        return this.removeById(id);
    }
}
