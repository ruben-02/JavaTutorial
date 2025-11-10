package singleinheritance;

public class Child extends Parent {
	
	
	public void add() {
		
		int a=10,b=50;
		int result=a+b;
		System.out.println("Sum of two number is:- " + result);
	}

	public static void main(String[] args) {
		
		
		Child obj = new Child();
		obj.add();
		obj.display();
		

	}

}
