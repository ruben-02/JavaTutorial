package exceptiontutorial;

public class ExceptionExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a[] = new int[3];
			a[3] = 3/10;
		
			
		}
		
		catch(ArrayIndexOutOfBoundsException e1) {
			System.out.println(e1);
		}
		
		catch(ArithmeticException e2) {
			System.out.println(e2);
		}

	}

}
