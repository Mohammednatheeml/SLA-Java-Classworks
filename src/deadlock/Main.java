package deadlock;

public class Main {

	public static void main(String[] args) {
		ClassA a = new ClassA();
		Thread thread1 = new Thread(()->{
			a.team1(null);
		});
		
		thread1.start();

	}

}
