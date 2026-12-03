package collections;

import java.util.TreeSet;

public class TreeSetExample {
	public static void main(String[] args) {
		
		//Doesnt allow duplicates , not follow insertion , assending order
		TreeSet<Integer> data = new TreeSet<Integer>();
		data.add(10);
		data.add(20);
		data.add(30);
		data.add(50);
		data.add(40);
		data.add(10);
		data.remove(10); //remove the value
		System.out.println(data.size());
		System.out.println(data.first());
		System.out.println(data);
		System.out.println(data.contains(20));
		data.clear();
		System.out.println(data.isEmpty());
		System.out.println(data);
		
		TreeSet<String> names = new TreeSet<String>();
		names.add("Natheem");
		names.add("Ashik");
		names.add("Rafi");
		names.add("Lukman");
		names.add("Shahuban");
		names.add("alex");
		//idhula alex mattum i gave in small letter so it comes in last because it follows ascending order
		
		System.out.println(names);
	}

}
