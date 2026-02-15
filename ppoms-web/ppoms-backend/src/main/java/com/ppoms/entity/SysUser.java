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
@TableName("sys_user")
public class SysUser extends BaseEntity {

    private String username;
    private String password;
    private String realName;
    private Long deptId;
    
    @TableField(exist = false)
    private String deptName;
    
    @TableField(exist = false)
    private List<Long> roleIds;

    private Integer status; // 1:正常, 0:禁用

}
