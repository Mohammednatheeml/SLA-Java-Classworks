package deadlock;

public class ClassA {
	synchronized void team1(ClassB classb) {
		System.out.println("Deadlock method 1");
		classb.normal2();
	}
	
	public void normal1() {
		System.out.println("Normal Mthod 1");
	}
}
