package com.teomanozen;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class PaymentApp {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("--- Payment System ---");
            System.out.println("1. CreditCard\n2. Paypal\n3. ApplePay");
            System.out.println("!!! Press 0 for exit !!!");
            System.out.println("Enter your choice: ");

            String choice = scanner.nextLine();
            if (choice.equals("0")) break;

            try {
                Payment payment = PaymentFactory.createPayment(choice);
                PaymentService paymentService = new PaymentService(payment);

                System.out.println("Enter amount to pay: ");
                double amount = scanner.nextDouble();
                scanner.nextLine();

                paymentService.pay(amount);
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }

    }
}