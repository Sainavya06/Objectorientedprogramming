abstract class Ani{
	abstract void sound();
		void eat() {
			System.out.println("animal is eating");
	}
}
class Dogi extends Ani{
	//override
	void sound() {
		System.out.println("Bow Bow");
	}
}
class Caty  extends Ani{
	//override
	void sound() {
		System.out.println("Meow");
	}
}
public class Abstract {
public static void main(String[] args) {
	Dogi a=new Dogi();
	a.sound();
	a.eat();//here there we are showing the abstract method implementation
	Caty c=new Caty();
	c.sound();
}
}
