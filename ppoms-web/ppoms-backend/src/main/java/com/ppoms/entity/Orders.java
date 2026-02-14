package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Accessors(chain = true)
@TableName("orders")
public class Orders implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId
    private String number;
    private String yymm;
    private String category;
    private String taskName;
    private String unit;
    private LocalDate date;
    private LocalDateTime createdAt;

    @TableField(exist = false)
    private List<OrderDetail> details;
}
