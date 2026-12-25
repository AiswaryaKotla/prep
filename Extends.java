class Extends{

	public static void main(String[] args){
		Savings s = new Savings();
		s.details();
		s.interestAmount();
	}
}

class BankAccount{

	String name = "Aishu";
	double balance = 50000;

	void details(){
		System.out.println("Account holder name: "+name+"\nBalance: "+balance);
	}
}

class Savings extends BankAccount{
	
	double interestRate = 5.5;
	
	void interestAmount(){
		double interest = balance * interestRate / 100;
		System.out.println("Interest amount: "+interest);
	}
}