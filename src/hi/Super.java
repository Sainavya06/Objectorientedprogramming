package hi;
class Parent{
	int n=200;
	void run() {
		System.out.println("running");
	}
}
class Child extends Parent{
	void stop() {
		System.out.println(super.n);
		super.run();
	}
}
public class Super {
public static void main(String[] args) {
Child p=new Child();
	p.stop();
}
}

