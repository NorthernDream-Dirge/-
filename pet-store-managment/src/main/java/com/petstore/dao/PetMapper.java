package com.petstore.dao;

import com.petstore.entity.Pet;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PetMapper {

    @Select("SELECT * FROM pet")
    List<Pet> findAll();

    @Select("SELECT * FROM pet WHERE id = #{id}")
    Pet findById(Long id);

    @Insert("INSERT INTO pet (name, category, price, stock, description) " +
            "VALUES (#{name}, #{category}, #{price}, #{stock}, #{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Pet pet);

    @Update("UPDATE pet SET name=#{name}, category=#{category}, price=#{price}, " +
            "stock=#{stock}, description=#{description} WHERE id=#{id}")
    void update(Pet pet);

    @Delete("DELETE FROM pet WHERE id = #{id}")
    void delete(Long id);
}