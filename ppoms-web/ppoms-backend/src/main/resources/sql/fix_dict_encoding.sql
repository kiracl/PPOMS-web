-- Fix encoding issues for business_plan_month
UPDATE sys_dict_type SET dict_name = '计划月份', remark = '月度计划月份列表' WHERE dict_type = 'business_plan_month';
