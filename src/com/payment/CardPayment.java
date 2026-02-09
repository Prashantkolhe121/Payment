package com.payment;

public class CardPayment implements PaymentStrategy {

	@Override
	public void pay(double amount) {
		System.out.println("Payment method is cardPayment :: " + amount);
		
	}
	
	

}
