package com.petstore.controller;

import com.petstore.entity.PetSupplies;
import com.petstore.service.PetSuppliesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/supplies")
public class PetSuppliesController {

    @Autowired
    private PetSuppliesService petSuppliesService;

    @GetMapping("/list")
    public String list(Model model) {
        List<PetSupplies> supplies = petSuppliesService.getAllSupplies();
        model.addAttribute("supplies", supplies);
        return "supplies/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "supplies/add";
    }

    @PostMapping("/add")
    public String add(PetSupplies supplies) {
        petSuppliesService.addSupplies(supplies);
        return "redirect:/supplies/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        PetSupplies supplies = petSuppliesService.getSuppliesById(id);
        model.addAttribute("supplies", supplies);
        return "supplies/edit";
    }

    @PostMapping("/edit")
    public String edit(PetSupplies supplies) {
        petSuppliesService.updateSupplies(supplies);
        return "redirect:/supplies/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        petSuppliesService.deleteSupplies(id);
        return "redirect:/supplies/list";
    }
}