package chandusvpp;


class Z{
	
void show() {
	System.out.println("running");
}
}
class X extends Z{
	
	void run() {
		System.out.println("dance");
		
	}
	
}
class Y extends Z{
	
	void all() {
	System.out.println("alling");

}
	}
class Hy{
	public static void main(String[] args) {
		X x=new X();
		x.run();
		x.show();
		Y y=new Y();
		y.all();
		y.show();
		}
}