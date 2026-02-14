
-- Users
INSERT INTO sys_user (id, username, password, real_name, status, create_time) VALUES 
(1, 'admin', '$2a$10$4flNXEBH8F5xtfPGEiOba.hUMnhdj/yS82bPVh1VOMBFwdmZNIKvy', 'Super Admin', 1, NOW());

-- Roles
INSERT INTO sys_role (id, role_name, role_code, description, create_time) VALUES 
(1, 'Administrator', 'admin', 'Super Administrator with all permissions', NOW());

-- User Role
INSERT INTO sys_user_role (user_id, role_id) VALUES (1, 1);

-- Menus (System)
INSERT INTO sys_menu (id, parent_id, menu_name, path, component, perms, icon, order_num, menu_type) VALUES
(1, 0, 'System Management', '/system', NULL, NULL, 'setting', 1, 'M'),
(2, 1, 'User Management', 'user', 'system/user/index', 'system:user:list', 'user', 1, 'C'),
(3, 1, 'Role Management', 'role', 'system/role/index', 'system:role:list', 'lock', 2, 'C'),
(4, 1, 'Menu Management', 'menu', 'system/menu/index', 'system:menu:list', 'menu', 3, 'C'),
(5, 1, 'Dict Management', 'dict', 'system/dict/index', 'system:dict:list', 'list', 4, 'C'),
(6, 1, 'AI Config', 'ai-config', 'system/ai-config/index', 'system:ai-config:list', 'cpu', 5, 'C'),
(7, 1, 'Knowledge Base', 'knowledge', 'system/knowledge/index', 'system:knowledge:list', 'folder', 6, 'C');

-- Menus (Business)
INSERT INTO sys_menu (id, parent_id, menu_name, path, component, perms, icon, order_num, menu_type) VALUES
(10, 0, 'Business Management', '/business', NULL, NULL, 'money', 2, 'M'),
(11, 10, 'Supplier Management', 'supplier', 'business/supplier/index', 'business:supplier:list', 'user', 1, 'C'),
(12, 10, 'Monthly Plan', 'purchase-plan', 'business/purchase-plan/index', 'business:purchase-plan:list', 'calendar', 2, 'C'),
(13, 10, 'Purchase Order', 'order', 'business/order/index', 'business:order:list', 'shopping-cart', 3, 'C'),
(14, 10, 'Inbound', 'inbound', 'business/inbound/index', 'business:inbound:list', 'box', 4, 'C'),
(15, 10, 'Invoice', 'invoice', 'business/invoice/index', 'business:invoice:list', 'tickets', 5, 'C'),
(16, 10, 'Reconciliation', 'reconciliation', 'business/reconciliation/index', 'business:reconciliation:list', 'money', 6, 'C');

-- Role Menu (Admin gets all)
INSERT INTO sys_role_menu (role_id, menu_id) SELECT 1, id FROM sys_menu;

-- Dictionary Types
INSERT INTO sys_dict_type (id, dict_name, dict_type, status, remark) VALUES
(1, 'User Gender', 'sys_user_sex', '0', 'User gender list'),
(2, 'Common Status', 'sys_normal_disable', '0', 'Common status list');

-- Dictionary Data
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, is_default, status) VALUES
(1, 'Male', '0', 'sys_user_sex', 'Y', '0'),
(2, 'Female', '1', 'sys_user_sex', 'N', '0'),
(3, 'Unknown', '2', 'sys_user_sex', 'N', '0'),
(1, 'Normal', '0', 'sys_normal_disable', 'Y', '0'),
(2, 'Disabled', '1', 'sys_normal_disable', 'N', '0');

-- Plan Months
INSERT INTO plan_months (name) VALUES ('2601'), ('2602'), ('2603'), ('2604'), ('2605'), ('2606'), ('2607'), ('2608'), ('2609'), ('2610'), ('2611'), ('2612');

-- Contract Categories
INSERT INTO contract_categories (name) VALUES ('Purchase'), ('Service'), ('Construction');
