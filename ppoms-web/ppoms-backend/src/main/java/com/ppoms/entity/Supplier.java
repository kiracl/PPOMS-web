package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName("suppliers")
public class Supplier extends BaseEntity {
    private String name;
    private String code;
    private String contact;
    private String phone;
    private String address;
    private String status;
}
