package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("inbound_orders")
public class InboundOrder extends BaseEntity {
    private String inboundNo;
    private Long contractOrderId;
    private String contractNo;
    private String orderNo;
    private String purchPlanNo;
    private String specModel;
    private BigDecimal orderQty;
    private BigDecimal inboundQty;
    private String warehouseNo;
    private LocalDate inboundDate;
    private String operator;
    private String remarks;
    private Long invoiceId;
}
