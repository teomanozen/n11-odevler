package com.teomanozen;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PaymentApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PaymentService paymentService;

        System.out.println("--- Payment System ---");
        System.out.println("1. Credit Card\n2. Paypal\n3. Apple Pay");
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            CreditCard creditCard = new CreditCard();
            paymentService = new PaymentService(creditCard);
        } else if (choice == 2) {
            Paypal paypal = new Paypal();
            paymentService = new PaymentService(paypal);
        }
        else if (choice == 3) {
            ApplePay applePay = new ApplePay();
            paymentService = new PaymentService(applePay);
        }
        else {
            System.out.println("Invalid choice");
            return;
        }

        System.out.println("Enter amount to pay: ");
        double amount = scanner.nextDouble();

        paymentService.pay(amount);
    }
}