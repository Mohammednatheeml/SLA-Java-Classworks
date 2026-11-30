package deadlock;

public class ClassB {
	synchronized void team2(ClassA classa) {
		System.out.println("Deadlock method 2");
		classa.normal1();
	}
	
	public void normal2() {
		System.out.println("Normal Mthod 2");
	}
}
