package com.petstore.dao;

import com.petstore.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {

    @Select("SELECT o.*, m.name as memberName, p.name as petName " +
            "FROM `order` o " +
            "LEFT JOIN member m ON o.member_id = m.id " +
            "LEFT JOIN pet p ON o.pet_id = p.id")
    List<Order> findAll();

    @Select("SELECT * FROM `order` WHERE id = #{id}")
    Order findById(Long id);

    @Insert("INSERT INTO `order` (member_id, pet_id, quantity, total_price, status) " +
            "VALUES (#{memberId}, #{petId}, #{quantity}, #{totalPrice}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Order order);

    @Update("UPDATE `order` SET status=#{status} WHERE id=#{id}")
    void updateStatus(@Param("id") Long id, @Param("status") String status);
}