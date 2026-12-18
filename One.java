package chandusvpp;

class A{
	void run() {
		System.out.println("run");
		
	}
}
class B extends A{
void stop() {
		System.out.println("stop");
	}
}
class C extends B{
	void dance() {
System.out.println("dancing");		
	}
}
class One{
public static void main(String[] args) {
	C c=new C();
	c.run();
	c.stop();
	c.dance();
	
	
}
	
}
