-- Add business_plan_month dictionary type
INSERT INTO sys_dict_type (dict_name, dict_type, status, remark) VALUES ('计划月份', 'business_plan_month', '0', '月度计划月份列表');

-- Add dictionary data for 2026
INSERT INTO sys_dict_data (dict_sort, dict_label, dict_value, dict_type, is_default, status) VALUES 
(1, '2601', '2601', 'business_plan_month', 'N', '0'),
(2, '2602', '2602', 'business_plan_month', 'N', '0'),
(3, '2603', '2603', 'business_plan_month', 'N', '0'),
(4, '2604', '2604', 'business_plan_month', 'N', '0'),
(5, '2605', '2605', 'business_plan_month', 'N', '0'),
(6, '2606', '2606', 'business_plan_month', 'N', '0'),
(7, '2607', '2607', 'business_plan_month', 'N', '0'),
(8, '2608', '2608', 'business_plan_month', 'N', '0'),
(9, '2609', '2609', 'business_plan_month', 'N', '0'),
(10, '2610', '2610', 'business_plan_month', 'N', '0'),
(11, '2611', '2611', 'business_plan_month', 'N', '0'),
(12, '2612', '2612', 'business_plan_month', 'N', '0');
