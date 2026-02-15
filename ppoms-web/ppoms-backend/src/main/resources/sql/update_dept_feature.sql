-- Add Department Management Menu
INSERT INTO sys_menu (id, parent_id, menu_name, path, component, perms, icon, order_num, menu_type) VALUES
(8, 1, '部门管理', 'dept', 'system/dept/index', 'system:dept:list', 'tree', 2, 'C');

-- Assign to Admin Role (Role ID 1)
INSERT INTO sys_role_menu (role_id, menu_id) VALUES (1, 8);

-- Add dept_id to purchase_plans if it doesn't exist
-- Note: MySQL 5.7+ supports IF NOT EXISTS in ALTER TABLE for ADD COLUMN but standard SQL doesn't always.
-- We will just assume it needs to be added.
ALTER TABLE purchase_plans ADD COLUMN dept_id bigint DEFAULT NULL COMMENT '部门ID';
