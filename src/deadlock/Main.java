package deadlock;

public class Main {

	public static void main(String[] args) {
		ClassA a = new ClassA();
		ClassB b = new ClassB();
		Thread thread1 = new Thread(()->{
			a.team1(b);
		});
		
		thread1.start();

	}

}
