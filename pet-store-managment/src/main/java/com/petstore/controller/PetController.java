package com.petstore.controller;

import com.petstore.entity.Pet;
import com.petstore.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pet")
public class PetController {

    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("pets", pets);
        return "pet/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "pet/add";
    }

    @PostMapping("/add")
    public String add(Pet pet) {
        petService.addPet(pet);
        return "redirect:/pet/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        Pet pet = petService.getPetById(id);
        model.addAttribute("pet", pet);
        return "pet/edit";
    }

    @PostMapping("/edit")
    public String edit(Pet pet) {
        petService.updatePet(pet);
        return "redirect:/pet/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        petService.deletePet(id);
        return "redirect:/pet/list";
    }
}