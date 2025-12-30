package com.petstore.controller;

import com.petstore.entity.GroomingService;
import com.petstore.service.GroomingServiceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/grooming/service")
public class GroomingServiceController {

    @Autowired
    private GroomingServiceService groomingServiceService;

    @GetMapping("/list")
    public String list(Model model) {
        List<GroomingService> services = groomingServiceService.getAllServices();
        model.addAttribute("services", services);
        return "grooming/service/list";
    }

    @GetMapping("/add")
    public String addPage() {
        return "grooming/service/add";
    }

    @PostMapping("/add")
    public String add(GroomingService service) {
        groomingServiceService.addService(service);
        return "redirect:/grooming/service/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        GroomingService service = groomingServiceService.getServiceById(id);
        model.addAttribute("service", service);
        return "grooming/service/edit";
    }

    @PostMapping("/edit")
    public String edit(GroomingService service) {
        groomingServiceService.updateService(service);
        return "redirect:/grooming/service/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        groomingServiceService.deleteService(id);
        return "redirect:/grooming/service/list";
    }
}