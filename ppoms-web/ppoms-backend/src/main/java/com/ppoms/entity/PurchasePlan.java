package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("purchase_plans")
public class PurchasePlan extends BaseEntity {
    private String planMonth;
    private String department;
    private String status; // 0:草稿, 1:已提交, 2:已审核
    private String createBy;

    @TableField(exist = false)
    private List<PurchasePlanItem> items;
}
