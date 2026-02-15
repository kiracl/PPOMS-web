-- Add update_time column to sys_dept table
ALTER TABLE sys_dept ADD COLUMN update_time datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间';
