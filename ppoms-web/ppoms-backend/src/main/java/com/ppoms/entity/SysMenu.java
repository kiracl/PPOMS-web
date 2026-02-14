package com.ppoms.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sys_menu")
public class SysMenu {
    
    @com.baomidou.mybatisplus.annotation.TableId
    private Long id;
    
    private Long parentId;
    private String menuName;
    private String path;
    private String component;
    private String perms;
    private String icon;
    private Integer orderNum;
    private String menuType; // M:目录, C:菜单, F:按钮

    @TableField(exist = false)
    private List<SysMenu> children;
}
