package multipleinheritance;

public class Child implements Parent1, Parent2 {
	
	public void show() {
		System.out.println("inheriting Parent1");
	}
	
	public void display() {
		System.out.println("inheriting from Parent2");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj = new Child();
		obj.show();
		obj.display();
		
		
		

	}

}
