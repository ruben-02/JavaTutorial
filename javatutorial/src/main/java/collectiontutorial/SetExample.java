package collectiontutorial;

import java.util.HashSet;
import java.util.Set;

public class SetExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set <Integer> s1 = new HashSet<Integer>();
		Set <Integer> s2 = new HashSet<Integer>();
		s1.add(34);
		s1.add(78);
		s1.add(67);
		s2.add(45);
		s2.add(55);
		s2.add(85);
		System.out.println(s1);
		System.out.println(s2);
		
		s1.addAll(s2);
		System.out.println(s1);
		System.out.println(s1.size());
		System.out.println(s1.isEmpty());
		System.out.println(s2.contains(77));
		s1.remove(85);
		System.out.println(s1);
		s1.removeAll(s2);
		System.out.println(s1);
		s2.clear();
		System.out.println(s2);
		
		

	}

}
