package com.petstore.controller;

import com.petstore.entity.GroomingAppointment;
import com.petstore.entity.Member;
import com.petstore.entity.Pet;
import com.petstore.service.GroomingAppointmentService;
import com.petstore.service.MemberService;
import com.petstore.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/grooming/appointment")
public class GroomingAppointmentController {

    @Autowired
    private GroomingAppointmentService groomingAppointmentService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public String list(Model model) {
        List<GroomingAppointment> appointments = groomingAppointmentService.getAllAppointments();
        model.addAttribute("appointments", appointments);
        return "grooming/appointment/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        List<Member> members = memberService.getAllMembers();
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("members", members);
        model.addAttribute("pets", pets);
        return "grooming/appointment/add";
    }

    @PostMapping("/add")
    public String add(GroomingAppointment appointment) {
        appointment.setStatus("PENDING");
        groomingAppointmentService.addAppointment(appointment);
        return "redirect:/grooming/appointment/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        GroomingAppointment appointment = groomingAppointmentService.getAppointmentById(id);
        List<Member> members = memberService.getAllMembers();
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("appointment", appointment);
        model.addAttribute("members", members);
        model.addAttribute("pets", pets);
        return "grooming/appointment/edit";
    }

    @PostMapping("/edit")
    public String edit(GroomingAppointment appointment) {
        groomingAppointmentService.updateAppointment(appointment);
        return "redirect:/grooming/appointment/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        groomingAppointmentService.deleteAppointment(id);
        return "redirect:/grooming/appointment/list";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam Long id, @RequestParam String status, @RequestParam(required = false) Integer actualDuration) {
        GroomingAppointment appointment = groomingAppointmentService.getAppointmentById(id);
        appointment.setStatus(status);
        if (actualDuration != null) {
            appointment.setActualDuration(actualDuration);
        }
        groomingAppointmentService.updateAppointment(appointment);
        return "redirect:/grooming/appointment/list";
    }
}