package java8;
@FunctionalInterface
interface k{
	void show();
}
public class Funi {
	public static void main(String[] args) {
		k l=new k() {
			public void show() {
				
				System.out.println("hi");
				
			}
		};
		
		l.show();
	}

}
