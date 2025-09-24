package com.FreshCart.FreshCart.request;

public class OrderRequest {
    private Long shippingadressid ;
    private String paymentMethod ;

    public OrderRequest(Long shippingadressid, String paymentMethod) {
        this.shippingadressid = shippingadressid;
        this.paymentMethod = paymentMethod;
    }

    public Long getShippingadressid() {
        return shippingadressid;
    }

    public void setShippingadressid(Long shippingadressid) {
        this.shippingadressid = shippingadressid;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
