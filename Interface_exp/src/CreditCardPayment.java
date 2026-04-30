
 interface Ipayment {
	void pay(double amount);
}
 
 public class CreditCardPayment implements Ipayment{

	@Override
	public void pay(double amount) {
		System.out.println("Credit card payment");
		
	}
	 
	public static void main(String[] args) {
		Ipayment payment = new CreditCardPayment();
		payment.pay(1234);
	}
 }
