package com.teomanozen;

public class Paypal implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " TL via PayPal successful.");
    }
}
