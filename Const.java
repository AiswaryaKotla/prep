class Const{

	int id;
	String name;
	
	Const(String n, int i){
		name = n;
		id = i;
	}

	int display(){
		System.out.println("Name is: "+name+" Id is: "+id);
return 99;
	}

	public static void main(String[] args){
		Const c = new Const("Aishu",18);
		c.display();
	}
}
