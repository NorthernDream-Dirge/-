package com.petstore.entity;

public class SuppliesOrderItem {
    private Long id;
    private Long orderId;
    private Long suppliesId;
    private Integer quantity;
    private Double unitPrice;
    private Double subtotal;

    // 关联信息
    private String suppliesName;

    // Getter和Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }
    public Long getSuppliesId() { return suppliesId; }
    public void setSuppliesId(Long suppliesId) { this.suppliesId = suppliesId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
    public String getSuppliesName() { return suppliesName; }
    public void setSuppliesName(String suppliesName) { this.suppliesName = suppliesName; }
}