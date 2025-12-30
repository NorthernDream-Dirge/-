package com.petstore.dao;

import com.petstore.entity.PetSupplies;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PetSuppliesMapper {

    @Select("SELECT * FROM pet_supplies")
    List<PetSupplies> findAll();

    @Select("SELECT * FROM pet_supplies WHERE id = #{id}")
    PetSupplies findById(Long id);

    @Insert("INSERT INTO pet_supplies (name, category, brand, price, stock, description, image_url) " +
            "VALUES (#{name}, #{category}, #{brand}, #{price}, #{stock}, #{description}, #{imageUrl})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(PetSupplies petSupplies);

    @Update("UPDATE pet_supplies SET name=#{name}, category=#{category}, brand=#{brand}, " +
            "price=#{price}, stock=#{stock}, description=#{description}, image_url=#{imageUrl} WHERE id=#{id}")
    void update(PetSupplies petSupplies);

    @Delete("DELETE FROM pet_supplies WHERE id = #{id}")
    void delete(Long id);

    @Update("UPDATE pet_supplies SET stock = stock - #{quantity} WHERE id = #{id} AND stock >= #{quantity}")
    int decreaseStock(@Param("id") Long id, @Param("quantity") Integer quantity);
}