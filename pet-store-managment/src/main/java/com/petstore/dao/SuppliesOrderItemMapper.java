package com.petstore.dao;

import com.petstore.entity.SuppliesOrderItem;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SuppliesOrderItemMapper {

    @Select("SELECT soi.*, ps.name as suppliesName " +
            "FROM supplies_order_item soi " +
            "LEFT JOIN pet_supplies ps ON soi.supplies_id = ps.id " +
            "WHERE soi.order_id = #{orderId}")
    List<SuppliesOrderItem> findByOrderId(Long orderId);

    @Insert("INSERT INTO supplies_order_item (order_id, supplies_id, quantity, unit_price, subtotal) " +
            "VALUES (#{orderId}, #{suppliesId}, #{quantity}, #{unitPrice}, #{subtotal})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(SuppliesOrderItem orderItem);

    @Delete("DELETE FROM supplies_order_item WHERE order_id = #{orderId}")
    void deleteByOrderId(Long orderId);
}