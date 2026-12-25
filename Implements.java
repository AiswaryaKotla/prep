class Implements{

	public static void main(String[] args){

	UPI u = new UPI();
	Card c = new Card();

	u.amount(1000);
	u.status();

	c.amount(8000);
	c.status();

	}

}

interface Payment{

	void amount(int amt);
	void status();
}

class UPI implements Payment{

	public void amount(int amt){
		System.out.println("amount via UPI is: "+amt);
	}

	public void status(){
		System.out.println("Payment via UPI passed");
	}
}

class Card implements Payment{

	public void amount(int amt){
		System.out.println("amount via card is: "+amt);
	}

	public void status(){
		System.out.println("Payment via card passed");
	}
}
