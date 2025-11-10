package exceptiontutorial;

public class ExceptionExample4 {

	public static void main(String[] args)  throws VotingException{
		// TODO Auto-generated method stub
		int x = 8;
		if(x>=18) {
			System.out.println("Eligible for voting");
		}
		
		else {
			throw new VotingException("under age limit");
		}

	}

}
