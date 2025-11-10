package abstractiontutorial;

public class ChildAbstract  extends ParentAbstract{
	
	public void method() {
		System.out.println("inheriting from parent class");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChildAbstract obj = new ChildAbstract();
		obj.method();
		obj.show();

	}

}
