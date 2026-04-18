package com.teomanozen;

public class CreditCard implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Payment of " + amount + " TL via credit card successful.");
    }
}
