package collections;

import java.util.TreeMap;

public class TreeMapExample {


//	Stores data in Key-Value pairs.
//	Automatically sorts keys in ascending order.
//	Does not allow duplicate keys.
//	Allows duplicate values.
//	Does not allow null keys.
//	Allows multiple null values.
//	It is not synchronized (not thread-safe).
	
	public static void main(String[] args) {
		TreeMap<Integer, String> appointment = new TreeMap<Integer, String>();
		
		appointment.put(1, "Natheem");
		appointment.put(2, "Ashik");
		appointment.put(3, "Rafi");
		appointment.put(4, "Shahuban");
		appointment.put(5, "Lukman");
		appointment.put(6, "Rosan");
//		appointment.put(7, "Rosan");
		
		System.out.println(appointment.get(2));
//		System.out.println(appointment.remove(7));
		System.out.println(appointment.containsKey(3));
		System.out.println(appointment.containsValue("Shahuban"));
		System.out.println(appointment.firstKey());  // Returns smallest key
		System.out.println(appointment.lastKey());  // Returns Largest Key
		System.out.println(appointment.size());
		System.out.println(appointment);
		

	}

}
