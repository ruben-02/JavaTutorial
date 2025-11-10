package collectiontutorial;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Iteration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <Integer> l1 = new LinkedList <Integer>();
		l1.add(5);
		l1.add(10);
		l1.add(15);
		l1.add(20);
		
		Iterator <Integer> i= l1.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
		i.remove();
		System.out.println(l1);
		

	}

}
