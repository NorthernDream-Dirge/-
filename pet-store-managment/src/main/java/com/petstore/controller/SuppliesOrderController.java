package com.petstore.controller;

import com.petstore.entity.*;
import com.petstore.service.MemberService;
import com.petstore.service.PetSuppliesService;
import com.petstore.service.SuppliesOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/supplies/order")
public class SuppliesOrderController {

    @Autowired
    private SuppliesOrderService suppliesOrderService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private PetSuppliesService petSuppliesService;

    @GetMapping("/list")
    public String list(Model model) {
        List<SuppliesOrder> orders = suppliesOrderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "supplies/order/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        List<Member> members = memberService.getAllMembers();
        List<PetSupplies> supplies = petSuppliesService.getAllSupplies();
        model.addAttribute("members", members);
        model.addAttribute("supplies", supplies);
        return "supplies/order/add";
    }

    @PostMapping("/add")
    public String add(@RequestParam Long memberId,
                      @RequestParam String deliveryAddress,
                      @RequestParam String contactPhone,
                      @RequestParam String notes,
                      @RequestParam List<Long> suppliesIds,
                      @RequestParam List<Integer> quantities) {

        SuppliesOrder order = new SuppliesOrder();
        order.setMemberId(memberId);
        order.setDeliveryAddress(deliveryAddress);
        order.setContactPhone(contactPhone);
        order.setNotes(notes);
        order.setStatus("PENDING");

        List<SuppliesOrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0;

        for (int i = 0; i < suppliesIds.size(); i++) {
            Long suppliesId = suppliesIds.get(i);
            Integer quantity = quantities.get(i);

            if (quantity > 0) {
                PetSupplies supplies = petSuppliesService.getSuppliesById(suppliesId);
                if (supplies != null && supplies.getStock() >= quantity) {
                    SuppliesOrderItem item = new SuppliesOrderItem();
                    item.setSuppliesId(suppliesId);
                    item.setQuantity(quantity);
                    item.setUnitPrice(supplies.getPrice());
                    item.setSubtotal(supplies.getPrice() * quantity);

                    orderItems.add(item);
                    totalAmount += item.getSubtotal();
                }
            }
        }

        order.setTotalAmount(totalAmount);
        suppliesOrderService.addOrder(order, orderItems);

        return "redirect:/supplies/order/list";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        SuppliesOrder order = suppliesOrderService.getOrderById(id);
        model.addAttribute("order", order);
        return "supplies/order/detail";
    }

    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam Long id, @RequestParam String status) {
        SuppliesOrder order = suppliesOrderService.getOrderById(id);
        order.setStatus(status);
        suppliesOrderService.updateOrder(order);
        return "redirect:/supplies/order/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        suppliesOrderService.deleteOrder(id);
        return "redirect:/supplies/order/list";
    }
}