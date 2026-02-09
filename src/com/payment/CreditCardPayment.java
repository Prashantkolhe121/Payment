package com.payment;

public class CreditCardPayment implements PaymentStrategy {

	@Override
	public void pay(double amount) {
		System.out.println("Payment Method Credit card ::" + amount);
	}

}
