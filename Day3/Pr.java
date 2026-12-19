package Day3;

class L {
	void sound() {
		System.out.println("animal make sound");
	}
}
class H extends L{
	@Override
	void sound() {
		System.out.println("dog barks");
	}
}
class Z extends L{
	
	void sound() {
		System.out.println("cat meows");
	}
}
class Pr{
	public static void main(String[] args) {
		L l;
		l=new H();
		l.sound();
		l=new Z();
		l.sound();
	}
}
