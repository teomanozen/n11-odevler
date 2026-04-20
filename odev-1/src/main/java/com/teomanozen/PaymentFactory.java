package com.teomanozen;

public class PaymentFactory {

    public static Payment createPayment(String choice) {

        Class c;
        Payment payment = null;

        try {
            c = Class.forName("com.teomanozen." + choice);
            payment = (Payment) c.newInstance();
        }
        catch (Exception e) {
            e.printStackTrace();
        }


        //Eski mantık.
//        if (choice.equals("ApplePay")) {
//            payment = new ApplePay();
//        } else if (choice.equals("CreditCard")) {
//            payment = new CreditCard();
//        } else if (choice.equals("Paypal")) {
//            payment = new Paypal();
//        } else {
//            System.out.println("Invalid choice");
//        }
        return payment;

    }
}
