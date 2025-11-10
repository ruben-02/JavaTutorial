package collectiontutorial;


import java.util.LinkedList;
import java.util.List;

public class Iterator2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List <Integer> l1 = new LinkedList <Integer>();
		l1.add(5);
		l1.add(10);
		l1.add(15);
		l1.add(20);
		
		
		for (int n : l1) {
			System.out.println(n);
		}
		
		
		

	}

}
