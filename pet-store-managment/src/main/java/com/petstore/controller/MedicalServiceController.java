package com.petstore.controller;

import com.petstore.entity.MedicalService;
import com.petstore.service.MedicalServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/medical/service")
public class MedicalServiceController {

    @Autowired
    private MedicalServiceService medicalServiceService;

    @GetMapping("/list")
    public String list(Model model) {
        List<MedicalService> services = medicalServiceService.getAllServices();
        model.addAttribute("services", services);
        return "medical/service/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "medical/service/add";
    }

    @PostMapping("/add")
    public String add(MedicalService service) {
        medicalServiceService.addService(service);
        return "redirect:/medical/service/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        MedicalService service = medicalServiceService.getServiceById(id);
        model.addAttribute("service", service);
        return "medical/service/edit";
    }

    @PostMapping("/edit")
    public String edit(MedicalService service) {
        medicalServiceService.updateService(service);
        return "redirect:/medical/service/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        medicalServiceService.deleteService(id);
        return "redirect:/medical/service/list";
    }
}