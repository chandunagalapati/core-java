package Day3;

interface Ani{
void sound();
void eat();
}
class Dog2 implements Ani{
	public void sound() {
		System.out.println("dog");
	}
	public void eat() {
		System.out.println("dog eat chicken");
		
	}
}
public class Int{
	public static void main(String[] args) {
		Dog2 d=new Dog2();
		d.sound();
		d.eat();
	}
	
}
