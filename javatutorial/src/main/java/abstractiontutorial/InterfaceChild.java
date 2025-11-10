package abstractiontutorial;

public class InterfaceChild implements InterfaceParent {
	
	public void method() {
		System.out.println("this is a example of interface");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InterfaceChild obj = new InterfaceChild();
		obj.method();
		
		

	}

}
