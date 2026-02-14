package com.ppoms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ppoms.entity.PurchasePlanItem;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface PurchasePlanItemMapper extends BaseMapper<PurchasePlanItem> {
    
    @Select("SELECT * FROM purchase_plan_items WHERE plan_id = #{planId}")
    List<PurchasePlanItem> selectByPlanId(Long planId);

    @Delete("DELETE FROM purchase_plan_items WHERE plan_id = #{planId}")
    void deleteByPlanId(Long planId);
}
