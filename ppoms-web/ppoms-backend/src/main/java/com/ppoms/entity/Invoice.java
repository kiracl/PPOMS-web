package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("invoices")
public class Invoice extends BaseEntity {
    private String uuid;
    private String invoiceCode;
    private String invoiceNumber;
    private LocalDate date;
    private String sellerName;
    private String sellerTaxId;
    private String buyerName;
    private String buyerTaxId;
    private BigDecimal amountExcludingTax;
    private BigDecimal taxAmount;
    private BigDecimal totalAmount;
    private String status; // 新增, 已审核, etc.
    private String materialInboundNo;
    private String filePath;
    private String remarks;
    private String invoiceType;

    @TableField(exist = false)
    private List<InvoiceItem> items;
}
