class Animal{
	void sound() {
		System.out.println("animal makes sounds");
	}
}
class Dog extends Animal{
	//Overridden
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal{
	//Overridden
	void sound() {
		System.out.println("Cat meows");
	}
}
public class Runtimepolymorphism {
public static void main(String[] args) {
	Animal a;
	a=new Dog();
	a.sound();
	a=new Cat();
	a.sound();
}
}
