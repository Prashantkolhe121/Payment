package com.payment;

public class PaymentProcessor {

	public void process(String paymentType, double amount)
	{
		PaymentStrategy strategy = PaymentFactory.getPaymentMethod(paymentType);
		strategy.pay(amount);
	}
}
