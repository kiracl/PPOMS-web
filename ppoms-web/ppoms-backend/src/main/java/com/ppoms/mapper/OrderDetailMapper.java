package com.ppoms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ppoms.entity.OrderDetail;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OrderDetailMapper extends BaseMapper<OrderDetail> {
    
    @Select("SELECT * FROM order_details WHERE order_number = #{orderNumber}")
    List<OrderDetail> selectByOrderNumber(String orderNumber);

    @Delete("DELETE FROM order_details WHERE order_number = #{orderNumber}")
    void deleteByOrderNumber(String orderNumber);
}
