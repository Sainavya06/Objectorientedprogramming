interface Anms{
	void eat();
	void sound();
}
class Puppy implements Anms{
	public void eat(){
		System.out.println("Bowww");
}
	public void sound() {
		System.out.println("Meeoww");
	}
}
public class Interface {
public static void main(String[] args) {
	Puppy p=new Puppy();
	p.eat();
	p.sound();
}
}
