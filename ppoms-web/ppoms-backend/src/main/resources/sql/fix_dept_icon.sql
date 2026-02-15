-- Update Department Management icon to 'Share' (a valid Element Plus icon)
UPDATE sys_menu SET icon = 'share' WHERE menu_name = '部门管理';

-- Also ensure path and component are correct
UPDATE sys_menu SET path = 'dept', component = 'system/dept/index' WHERE menu_name = '部门管理';
