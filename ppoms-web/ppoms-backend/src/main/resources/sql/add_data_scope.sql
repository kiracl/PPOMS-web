-- Add data_scope column to sys_role table
-- 1: All Data
-- 2: Dept Data
-- 3: Self Data (Default)
ALTER TABLE sys_role ADD COLUMN data_scope char(1) DEFAULT '3' COMMENT '数据范围(1:全部, 2:本部门, 3:本人)';

-- Update Admin role to have All Data permission
UPDATE sys_role SET data_scope = '1' WHERE role_code = 'admin';
