package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Accessors(chain = true)
@TableName("order_details")
public class OrderDetail implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNumber;
    private String detailNo;
    private String itemName;
    private String purchaseItem;
    private String specModel;
    private String unit;
    private BigDecimal purchaseQty;
    private BigDecimal budgetWan;
    private String purchaseMethod;
    private String purchaseChannel;
    private String planRelease;
    private String inquiryPrice;
    private String auditPrice;
    private String supplier;
    private String remark;
    private LocalDate planTime;
    private String taxRate;
}
