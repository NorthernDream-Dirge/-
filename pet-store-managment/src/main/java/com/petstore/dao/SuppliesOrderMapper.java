package com.petstore.dao;

import com.petstore.entity.SuppliesOrder;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface SuppliesOrderMapper {

    @Select("SELECT so.*, m.name as memberName " +
            "FROM supplies_order so " +
            "LEFT JOIN member m ON so.member_id = m.id " +
            "ORDER BY so.order_time DESC")
    List<SuppliesOrder> findAll();

    @Select("SELECT so.*, m.name as memberName " +
            "FROM supplies_order so " +
            "LEFT JOIN member m ON so.member_id = m.id " +
            "WHERE so.id = #{id}")
    SuppliesOrder findById(Long id);

    @Insert("INSERT INTO supplies_order (member_id, total_amount, delivery_address, contact_phone, status, notes) " +
            "VALUES (#{memberId}, #{totalAmount}, #{deliveryAddress}, #{contactPhone}, #{status}, #{notes})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(SuppliesOrder order);

    @Update("UPDATE supplies_order SET status=#{status}, delivery_time=#{deliveryTime} WHERE id=#{id}")
    void update(SuppliesOrder order);

    @Delete("DELETE FROM supplies_order WHERE id = #{id}")
    void delete(Long id);
}