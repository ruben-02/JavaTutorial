package exceptiontutorial;

public class ExceptionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			int a= 10;
			int div = a/0;
			System.out.println(div);
		}
		
//		catch(Exception e) {
//			System.out.println(e);
//		}
//		
		
		finally {
			
			System.out.println("this code is from  finally block");
		}

	}

}
