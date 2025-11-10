package collectiontutorial;

import java.util.LinkedList;
import java.util.List;

public class CollectionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List <String> l1 = new LinkedList<String>();
		l1.add("red");
		l1.add("green");
		l1.add("blue");
		l1.add("black");
		l1.add("white");
		l1.add("red");
		System.out.println(l1);
		System.out.println(l1.get(1));
		l1.set(4, "Grey");
		System.out.println(l1);
		System.out.println(l1.size());
		System.out.println(l1.isEmpty());
		l1.remove(2);
		System.out.println(l1);
		System.out.println(l1.contains("red"));
		System.out.println(l1.indexOf("green"));
		System.out.println(l1.lastIndexOf("red"));
		
		
		

	}

}
