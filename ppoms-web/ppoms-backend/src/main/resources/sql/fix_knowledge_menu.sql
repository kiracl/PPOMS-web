-- Fix menu paths for Knowledge Base
-- Update parent menu (ID 7) path to match router structure (/system/knowledge)
UPDATE sys_menu SET path = '/system/knowledge', component = 'Layout', menu_type = 'M' WHERE id = 7;

-- Update child menu (ID 17) path to 'index' to be a valid child route
UPDATE sys_menu SET path = 'index', component = 'system/knowledge/index', menu_type = 'C' WHERE id = 17;
