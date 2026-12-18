class Cal{
	void add(int a) {
		System.out.println(a);
	}
	void add(int a,float b) {
		System.out.println(a+b);
	}
	void add(double a,int b,float c) {
		System.out.println(a+b+c);
	}
}
public class Polymorphism1 {
public static void main(String[] args) {
	Cal c=new Cal();
	c.add(3);
	c.add(10,2.3f);
	c.add(10.00,10,2.3f);
}
}
