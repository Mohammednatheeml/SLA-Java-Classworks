package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
	public static void main(String [] args) {
		
//		POINTS => Key represents the unique identifier , Value represents the data associated with that key , Each key must be unique , Values can be duplicated 
		HashMap<Integer, String> students = new HashMap<>();

		students.put(101, "Natheem");
		students.put(102, "Rahul");
		students.put(103, "Arun");

		System.out.println(students);
		
		HashMap<Integer, String> map = new HashMap<>();

		map.put(1, "Java");
		map.put(2, "Python");
		map.put(3, "SQL");

		System.out.println(map);
		System.out.println(map.get(2));
		map.putIfAbsent(2, "React");  //Adds a value only if the key is not already mapped.
		map.putIfAbsent(4, "Spring Boot");
		System.out.println(map);
		map.remove(2);
		map.replace(3, "MySQL");
		System.out.println(map.containsKey(1)); //check wheather the key exist
		System.out.println(map.containsValue("Java")); //check wheather the key exist
		System.out.println(map.size());
		System.out.println(map.isEmpty());
		
		for (Map.Entry<Integer, String> entry : map.entrySet()) {
		    System.out.println(entry.getKey() + " : " + entry.getValue());
		}
	}
}
