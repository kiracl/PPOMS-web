package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Accessors(chain = true)
@TableName("purchase_plan_items")
public class PurchasePlanItem implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long planId;
    private String itemName;
    private String specModel;
    private String unit;
    private BigDecimal planQty;
    private BigDecimal planBudget;
    private String remarks;
}
