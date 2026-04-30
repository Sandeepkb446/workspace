package com.inheritance;

 class Payment {
	public	void pay() {
			System.out.println("Payment.pay()");
		}
}

 class UPIPayment  extends Payment{
	 @Override
	 public  void pay() {
			System.out.println("UPIPayment.pay()");
		}
 }
 class DebitCardPayment extends Payment{
	 @Override
	 public	 void pay() {
			System.out.println("DebitCardPayment.pay()");
		}
 }
 
 class PaymentType {
	 void  paymentByUsing(Payment payment) {
		 payment.pay();
	 }
 }

 
 public class PaymentController{
	 public static void main(String args[]) {
		 
		 PaymentType paymentType = new PaymentType();
		 DebitCardPayment debitCardPayment = new DebitCardPayment();
		 paymentType.paymentByUsing(debitCardPayment);
		 
	 }
	 
 }
 
 
 
 
 
 
 
 