package collections;

import java.util.ArrayList;

public class ArrayListExample {
	
	public static void main(String[] args) {
		
		//POINTS => Allow duplicate elements , Follow iinsertion order, Index baseis
		ArrayList<String> array = new ArrayList<String>();
		array.add("Natheem");
		array.add("Ashik");
		array.add("Rafi");
		array.add("Shahuban");
		array.add("Lukman");
		System.out.println(array);
		array.set(0, "Lukman");
		array.add(1,"Natheem");
		array.remove(5);
		
		ArrayList<String> array1 = new ArrayList<String>();
		
		array1.add("kamal");
		array1.add("rosan");
		array.addAll(array1);
		
		System.out.println(array);
		System.out.println(array.get(0));
		System.out.println(array.size());
		System.out.println(array.isEmpty());
//		array.clear();
		System.out.println(array.isEmpty());
		System.out.println(array);
		
		System.out.println(array1);
		System.out.println(array.subList(1, 4));
		
		for(String name : array) {
		    System.out.println(name);
		}
	}

}
