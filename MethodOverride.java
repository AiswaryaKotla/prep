class MethodOverride{

	public static void main(String[] args){
		Savings s = new Savings();
		s.interestRate();
	}
}

class BankAccount{
	
	void interestRate(){
		System.out.println("3% for general accounts");
	}
}

class Savings extends BankAccount{

	@Override
	void interestRate(){
		System.out.println("6% for savings");
		super.interestRate();
	}
}