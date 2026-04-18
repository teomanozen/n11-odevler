package com.teomanozen;

public class PaymentService {

    Payment payment;

    public PaymentService(Payment payment) {
        this.payment = payment;
    }

    public void pay(double amount) {
        this.payment.pay(amount);
    }

}
