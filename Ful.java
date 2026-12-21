package java8;
@FunctionalInterface
interface  ku{
	void show();
}
public class Ful{
	public static void main(String[] args) {
		ku l=()->{
			System.out.println("hi chandu");
		};
		l.show();
	}
}
