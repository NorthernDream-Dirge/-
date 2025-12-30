package com.petstore.controller;

import com.petstore.entity.MedicalAppointment;
import com.petstore.entity.Member;
import com.petstore.entity.Pet;
import com.petstore.service.MedicalAppointmentService;
import com.petstore.service.MemberService;
import com.petstore.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@RequestMapping("/medical/appointment")
public class MedicalAppointmentController {

    @Autowired
    private MedicalAppointmentService medicalAppointmentService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public String list(Model model) {
        List<MedicalAppointment> appointments = medicalAppointmentService.getAllAppointments();
        model.addAttribute("appointments", appointments);
        return "medical/appointment/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        List<Member> members = memberService.getAllMembers();
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("members", members);
        model.addAttribute("pets", pets);
        return "medical/appointment/add";
    }

    @PostMapping("/add")
    public String add(MedicalAppointment appointment) {
        appointment.setStatus("PENDING");
        medicalAppointmentService.addAppointment(appointment);
        return "redirect:/medical/appointment/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Long id, Model model) {
        MedicalAppointment appointment = medicalAppointmentService.getAppointmentById(id);
        List<Member> members = memberService.getAllMembers();
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("appointment", appointment);
        model.addAttribute("members", members);
        model.addAttribute("pets", pets);
        return "medical/appointment/edit";
    }

    @PostMapping("/edit")
    public String edit(MedicalAppointment appointment) {
        medicalAppointmentService.updateAppointment(appointment);
        return "redirect:/medical/appointment/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        medicalAppointmentService.deleteAppointment(id);
        return "redirect:/medical/appointment/list";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam Long id, @RequestParam String status, @RequestParam(required = false) String doctorNotes) {
        MedicalAppointment appointment = medicalAppointmentService.getAppointmentById(id);
        appointment.setStatus(status);
        if (doctorNotes != null) {
            appointment.setDoctorNotes(doctorNotes);
        }
        medicalAppointmentService.updateAppointment(appointment);
        return "redirect:/medical/appointment/list";
    }
}