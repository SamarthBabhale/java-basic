package org.example;

public class UpiPayment extends BasePayment implements PaymentGateway{
int upiId;
UpiPayment(){

}
    @Override
    public void pay(double amount) {
        System.out.println(amount);
    }
}
