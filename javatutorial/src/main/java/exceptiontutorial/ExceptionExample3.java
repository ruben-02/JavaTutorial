package exceptiontutorial;

public class ExceptionExample3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int x = 8;
		if(x>=18) {
			System.out.println("Eligible");
		}
		
		else {
			throw new ArithmeticException("Age is under 18");
		}

	}

}
