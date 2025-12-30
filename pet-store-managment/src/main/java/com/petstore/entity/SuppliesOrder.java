package com.petstore.entity;

import java.time.LocalDateTime;
import java.util.List;

public class SuppliesOrder {
    private Long id;
    private Long memberId;
    private Double totalAmount;
    private String deliveryAddress;
    private String contactPhone;
    private String status;
    private LocalDateTime orderTime;
    private LocalDateTime deliveryTime;
    private String notes;

    // 关联信息
    private String memberName;
    private List<SuppliesOrderItem> orderItems;

    // Getter和Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }
    public LocalDateTime getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(LocalDateTime deliveryTime) { this.deliveryTime = deliveryTime; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
    public List<SuppliesOrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<SuppliesOrderItem> orderItems) { this.orderItems = orderItems; }
}