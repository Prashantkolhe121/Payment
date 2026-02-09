package com.payment;

public class PaymentSystem {

	public static void main(String[] args) {
	
		PaymentProcessor processor = new PaymentProcessor();
		processor.process("CREDIT", 1000.00);
		
		processor.process("UPI", 4000.00);
		
		processor.process("DEBIT", 5000.00);
		
		processor.process("ONLINE", 10000.00);

	}

}
