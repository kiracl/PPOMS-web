package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("reconciliations")
public class Reconciliation extends BaseEntity {
    private String reconciliationNo;
    private String supplier;
    private String status; // 待对账, etc.
    private BigDecimal totalAmount;
    private String remarks;
}
