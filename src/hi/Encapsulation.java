package hi;
class Demo3{
	String name;
int age,rollnumber;
void setAge(int age) {
	this.age=age;
}
int getAge() {
	return age;
}
}
public class Encapsulation {
public static void main(String[] args){
	Demo3 d=new Demo3();
	d.setAge(20);
	int f=d.getAge();
	System.out.println(f);
}
}
