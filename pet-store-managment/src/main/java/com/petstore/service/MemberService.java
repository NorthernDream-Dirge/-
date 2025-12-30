package com.petstore.service;

import com.petstore.dao.MemberMapper;
import com.petstore.entity.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberMapper memberMapper;

    public List<Member> getAllMembers() {
        return memberMapper.findAll();
    }

    public Member getMemberById(Long id) {
        return memberMapper.findById(id);
    }

    public void addMember(Member member) {
        memberMapper.insert(member);
    }

    public void updateMember(Member member) {
        memberMapper.update(member);
    }

    public void deleteMember(Long id) {
        memberMapper.delete(id);
    }
}