package com.teomanozen;

public class ApplePay implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " TL via Apple Pay successful.");
    }
}
