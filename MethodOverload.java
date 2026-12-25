class MethodOverload{
	
	void add(int a, int b){
		System.out.println(a+b);
	}

	void add(){
		System.out.println("No parameters to add");
	}

	void add(double a, double b){
		System.out.println(a+b);
	}

	public static void main(String[] args){
	MethodOverload obj = new MethodOverload();
		obj.add();
		obj.add(6,7);
		obj.add(5.0,1);
		obj.add(4.1,4.1);
	}
}