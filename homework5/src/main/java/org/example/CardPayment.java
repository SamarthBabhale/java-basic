package org.example;

public class CardPayment extends BasePayment implements PaymentGateway{
    int CardNumber;
    CardPayment(){

    }
    @Override
    public void pay(double amount) {
        System.out.println(amount);
    }

    public static void main(String[] args) {
        PaymentGateway paymentGateway=new UpiPayment();
        PaymentGateway paymentGatewa=new CardPayment();

        paymentGateway.pay(1000);
        paymentGatewa.pay(1000000);
    }
}
