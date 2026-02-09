package com.payment;

public class PaymentFactory {
	
	public static PaymentStrategy getPaymentMethod(String type)
	{
		if(type.equals("CREDIT"))
		 return new CreditCardPayment();
		else if(type.equals("UPI"))
		 return new UpiPayment();
		else if(type.equals("DEBIT"))
		 return new CardPayment();
		
		throw new IllegalArgumentException("Invalid Payment type");
	}

}
