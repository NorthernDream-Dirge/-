package com.petstore.dao;

import com.petstore.entity.Member;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MemberMapper {

    @Select("SELECT * FROM member")
    List<Member> findAll();

    @Select("SELECT * FROM member WHERE id = #{id}")
    Member findById(Long id);

    @Insert("INSERT INTO member (name, phone, email, address) " +
            "VALUES (#{name}, #{phone}, #{email}, #{address})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Member member);

    @Update("UPDATE member SET name=#{name}, phone=#{phone}, " +
            "email=#{email}, address=#{address} WHERE id=#{id}")
    void update(Member member);

    @Delete("DELETE FROM member WHERE id = #{id}")
    void delete(Long id);
}