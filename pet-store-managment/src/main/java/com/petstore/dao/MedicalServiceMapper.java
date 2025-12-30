package com.petstore.dao;

import com.petstore.entity.MedicalService;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MedicalServiceMapper {

    @Select("SELECT * FROM medical_service")
    List<MedicalService> findAll();

    @Select("SELECT * FROM medical_service WHERE id = #{id}")
    MedicalService findById(Long id);

    @Insert("INSERT INTO medical_service (name, description, price, duration) " +
            "VALUES (#{name}, #{description}, #{price}, #{duration})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(MedicalService medicalService);

    @Update("UPDATE medical_service SET name=#{name}, description=#{description}, " +
            "price=#{price}, duration=#{duration} WHERE id=#{id}")
    void update(MedicalService medicalService);

    @Delete("DELETE FROM medical_service WHERE id = #{id}")
    void delete(Long id);
}