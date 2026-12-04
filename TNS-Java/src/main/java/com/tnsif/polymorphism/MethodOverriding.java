package com.tnsif.polymorphism;
//demo for method overriding
class Payment{
	void makepayment() {
		System.out.println("processing payment");
	}
}
class UPI extends Payment{
	@Override
	void makepayment() {
		System.out.println("processing through UPI");
	}
}
class Creditcard extends Payment{
	@Override
	void makepayment() {
		System.out.println("processing through creditcard");
	}
}


public class MethodOverriding {
	public static void main(String[] args) {
		Payment p;
		p=new UPI();
		p.makepayment();
		p=new Creditcard();
		p.makepayment();

	}

}
