package hi;
class Animals{
	void walk() {
		System.out.println("walking");
	}
}

class Dog extends Animals{
	void run() {
		System.out.println("Running");
	}
}
class Cat extends Animals{
	void cute() {
		System.out.println("Cutie");
	}
}
public class Hierarichal {
public static void main(String[] args) {
	Dog d=new Dog();
	d.run();
	d.walk();
	Cat c=new Cat();
	c.cute();
	c.walk();

}
}
