package collections;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

public class DequeueExample {
	public void deque() {
		//In Java,Normally, a Queue follows FIFO (First In, First Out) but Deque stands for Double Ended Queue. It is a collection in which we can insert and delete elements from both the front and rear ends.
				Deque<Integer> dq = new ArrayDeque<>();

		        dq.add(10);
		        dq.add(20);
		        dq.add(30);
		        dq.addFirst(70);
		        dq.addLast(20);
		        dq.offerFirst(10); //offerfirst and addfirst is same
		        dq.offerLast(29);
		        dq.pollFirst(); //Remove first; returns null if empty
		        dq.removeFirst(); //Remove first element
		        
		        System.out.println(dq.getLast()); //Get last element
		        System.out.println(dq.peekLast()); //View Last Element
		        System.out.println(dq);
	}
	
	
	public void BlockedDeque() throws InterruptedException {
		//In Java, BlockingDeque stands for Blocking Double Ended Queue , It allows us to insert and remove elements from both ends, just like Deque. Additionally, it supports blocking operations.
		//If the Deque is full, an insertion operation can wait until space becomes available.
		//If the Deque is empty, a removal operation can wait until an element becomes available.
		
		BlockingDeque<Integer> dq = new LinkedBlockingDeque<>(3);
               
        dq.addFirst(10);
        dq.addLast(20);
        dq.addLast(30);
        
        System.out.println(dq.offer(12)); //ennoda size 3 thaan but offer use pannumbothu space irundha true nu return pannitu add aahum apd illana false varum ...error varaama irukanum na offer use pannalam
        System.out.println("Deque: " + dq);

        System.out.println("Removed: " + dq.takeFirst());

        System.out.println("After removal: " + dq);
	}
	public static void main(String[] args) throws InterruptedException {
		
		DequeueExample dequeueExample = new DequeueExample();
		dequeueExample.BlockedDeque();
	}

}
