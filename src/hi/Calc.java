package hi;
interface Caalc{
	double add();
	double sub();
	double mul();
}
class Operations implements Caalc{
	public double add(double a,double b) {
		return a+b;
	}
	public double sub(double a,double b) {
		return a-b;
	}
	public double mul(double a,double b) {
		return a*b;
	}
	public double add() {
		return 0;
	}
	public double sub() {
		return 0;
	}
	public double mul() {
		return 0;
	}
	
}

public class Calc {
public static void main(String[] args) {
	Operations o=new Operations();
	o.add(2,3);
	o.sub(5,2);
	o.mul(100,20);
}
}
