package com.oopsPractice;

public class Payment {
	
	
	void makePayment(int payment){
		payment=10+payment;
		System.out.println(payment+" done");
	}

	public static void main(String[] args) {
		Payment p=new Payment();//parent object & parent reference
		
		Payment p1=new UpiPayment();//parent object & child reference
		
//		UpiPayment up1=(UpiPayment) new Payment();//parent object & child reference
		
		UpiPayment up=new UpiPayment(); //child object & child reference
		
		CardPayment cp=new CardPayment();//child object & child reference
		
		CashPayment chp=new CashPayment();//child object  & child reference
		
		p.makePayment(10000);
		p1.makePayment(19823);
		up.makePayment(100000);
//		up1.makePayment(23734);
		cp.makePayment(10992);
		chp.makePayment(84838);

	}

}


class UpiPayment extends Payment{
	
	void makePayment(int payment) {
		System.out.println(payment+" done by Upi");
	}
}

class CardPayment extends Payment{
	void makePayment(int payment) {
		System.out.println(payment+" done by Card");
	}
	
}

class CashPayment extends Payment{
	void makePayment(int payment) {
		System.out.println(payment+" done by Cash");
	}
}
