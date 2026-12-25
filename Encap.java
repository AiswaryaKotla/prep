class Encap{

	private int balance = 1000;

	public void getBalance(){
		System.out.println("Balance is: "+balance);
	}

	public void deposit(int dep){
		balance += dep;
		System.out.println("after deposit: "+balance);
	}
	
	public static void main(String[] args){
		
		Encap e = new Encap();
		e.getBalance();
		e.deposit(1000);
	}
}