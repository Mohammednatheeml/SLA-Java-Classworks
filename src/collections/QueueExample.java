package collections;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class QueueExample {
	
	public void queue() {
		 Queue<Integer> q = new LinkedList<>();

	        q.add(10);
	        q.add(20);
	        q.add(30);

	        System.out.println("Queue: " + q);

	        System.out.println("Peek: " + q.peek());

	        System.out.println("Poll: " + q.poll());

	        System.out.println("After poll: " + q);

	        System.out.println("Remove: " + q.remove());

	        System.out.println("Final Queue: " + q);
	}
	
	
	
	public void blockingQueue() {
		BlockingQueue<Integer> q = new ArrayBlockingQueue<>(3);
                

        q.offer(10);
        q.offer(20);
        q.offer(30);

        System.out.println(q);
	}

	public static void main(String[] args) {
		

	       

	}

}
