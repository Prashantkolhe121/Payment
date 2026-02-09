package com.payment;

public class UpiPayment implements PaymentStrategy {

	@Override
	public void pay(double amount) {
        System.out.println("Payment method is UPI :: "+amount);		
	}

}
