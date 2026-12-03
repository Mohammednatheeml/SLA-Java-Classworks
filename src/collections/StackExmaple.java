package collections;

import java.util.Stack;

public class StackExmaple {

	public static void main(String[] args) {
		//In Java, Stack is a collection that follows the LIFO (Last In, First Out) principle.
		//That means the element inserted last will be removed first.
		//Stack is a class in the java.util package,It extends the Vector class.It follows the LIFO principle.It allows duplicate elements.It allows null elements.It is synchronized (thread-safe).
		
		Stack<Integer> stack = new Stack<>();
		stack.push(1);
		stack.push(2);
		stack.push(3);
		stack.push(4);
		stack.push(5);
		stack.push(6);
		
		stack.pop();
		
		System.out.println(stack.peek()); //Returns the top element without removing it
		System.out.println(stack.search(1)); //Search starts from the top , Position starts from 1 ,If the element is not found, it returns -1.
		System.out.println(stack.size());
		System.out.println(stack);






	}

}
