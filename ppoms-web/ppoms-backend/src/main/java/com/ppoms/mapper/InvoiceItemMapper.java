package com.ppoms.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ppoms.entity.InvoiceItem;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface InvoiceItemMapper extends BaseMapper<InvoiceItem> {
    @Select("SELECT * FROM invoice_items WHERE invoice_id = #{invoiceId}")
    List<InvoiceItem> selectByInvoiceId(Long invoiceId);

    @Delete("DELETE FROM invoice_items WHERE invoice_id = #{invoiceId}")
    void deleteByInvoiceId(Long invoiceId);
}
