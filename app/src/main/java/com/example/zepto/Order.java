package com.example.zepto;

public class Order {
    private int imageResId;
    private String orderStatus;
    private static String statusDate;
    private String orderId;
    private String deliverStatus;
    private String shipStatus;
    private String pName;
    private String expectedDate;

    public Order(int imageResId, String pName, String orderId,  String expectedDate, String orderStatus, String shipStatus, String deliverStatus){
        this.expectedDate = expectedDate;
        this.orderId = orderId;
        this.imageResId = imageResId;
        this.orderStatus = orderStatus;
        this.shipStatus = shipStatus;
        this.deliverStatus = deliverStatus;
        this.pName = pName;
    }

    public String getDeliverStatus() {
        return deliverStatus;
    }

    public void setDeliverStatus(String deliverStatus) {
        this.deliverStatus = deliverStatus;
    }

    public String getShipStatus() {
        return shipStatus;
    }

    public void setShipStatus(String shipStatus) {
        this.shipStatus = shipStatus;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public static String getStatusDate() {
        return statusDate;
    }

    public void setStatusDate(String statusDate) {
        this.statusDate = statusDate;
    }
    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getExpectedDate() {
        return expectedDate;
    }

    public void setExpectedDate(String expectedDate) {
        this.expectedDate = expectedDate;
    }
}
