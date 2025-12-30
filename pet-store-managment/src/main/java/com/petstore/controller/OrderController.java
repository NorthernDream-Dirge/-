package com.petstore.controller;

import com.petstore.entity.Member;
import com.petstore.entity.Order;
import com.petstore.entity.Pet;
import com.petstore.service.MemberService;
import com.petstore.service.OrderService;
import com.petstore.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public String list(Model model) {
        List<Order> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "order/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        List<Member> members = memberService.getAllMembers();
        List<Pet> pets = petService.getAllPets();
        model.addAttribute("members", members);
        model.addAttribute("pets", pets);
        return "order/add";
    }

    @PostMapping("/add")
    public String add(Order order) {
        // 计算总价
        Pet pet = petService.getPetById(order.getPetId());
        if (pet != null) {
            order.setTotalPrice(pet.getPrice() * order.getQuantity());
        }
        orderService.addOrder(order);
        return "redirect:/order/list";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam Long id, @RequestParam String status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/order/list";
    }
}