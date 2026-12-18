class Com{
	void add(int a) {            //compiletime polymorphism
		System.out.println(a);
	}
	void add(int a,int b) {      
		System.out.println(a+b);
	}
	void add(int a,int b,int c) {
		System.out.println(a+b+c);
	}
}
public class Polymorphism {
public static void main(String[] args) {
	Com c = new Com();
	c.add(10);
	c.add(10,20);
	c.add(10,20,30);
}
}
