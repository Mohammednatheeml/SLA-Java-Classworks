package collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
	public static void main(String [] args) {
		
//		POINTS => Key represents the unique identifier , Value represents the data associated with that key , Each key must be unique , Values can be duplicated 
//      HashMap does not guarantee sorted order, whereas TreeMap automatically sorts keys.		
		HashMap<Integer, String> students = new HashMap<>();

		students.put(101, "Natheem");
		students.put(100, "Logesh");
		students.put(98, "kishore");
		students.put(91, "nithesh");
		students.put(34, "selva");
		students.put(54, "krishna");
		students.put(56, "bala");
		students.put(54, "radeesh");
		students.put(98, "muthu");
		students.put(23, "iyyapan");
		students.put(112, "Rahul");
		students.put(74, "g");
		students.put(135, "Arun");

		System.out.println(students);
		
//		HashMap<Integer, String> map = new HashMap<>();
//
//		map.put(1, "Java");
//		map.put(2, "Python");
//		map.put(3, "SQL");
//
//		System.out.println(map);
//		System.out.println(map.get(2));
//		map.putIfAbsent(2, "React");  //Adds a value only if the key is not already mapped.
//		map.putIfAbsent(4, "Spring Boot");
//		System.out.println(map);
//		map.remove(2);
//		map.replace(3, "MySQL");
//		System.out.println(map.containsKey(1)); 
//		System.out.println(map.containsValue("Java")); 
//		System.out.println(map.size());
//		System.out.println(map.isEmpty());
		
//		for(Map.Entry<Integer, String> entry : map.entrySet()) {
//			System.out.println(entry.getKey() + ":" + entry.getValue());
//		}
	}
}
