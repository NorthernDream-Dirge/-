package com.petstore.controller;

import com.petstore.entity.Member;
import com.petstore.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/member")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Member> members = memberService.getAllMembers();
        model.addAttribute("members", members);
        return "member/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "member/add";
    }

    @PostMapping("/add")
    public String add(Member member) {
        memberService.addMember(member);
        return "redirect:/member/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Member member = memberService.getMemberById(id);
        model.addAttribute("member", member);
        return "member/edit";
    }

    @PostMapping("/edit")
    public String edit(Member member) {
        memberService.updateMember(member);
        return "redirect:/member/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        memberService.deleteMember(id);
        return "redirect:/member/list";
    }
}