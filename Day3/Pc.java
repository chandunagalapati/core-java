package Day3;

class C{
	void add(int a) {
		System.out.println(a);
	}
	
	void add(int a,int b) {
		System.out.println(a+b);
	}
	void add(int a,int b,int c) {
		System.out.println(a+b+c);	
}
}
class Pc{
	public static void main(String[] args) {
		C c=new C();
		c.add(10);
		c.add(10,20);
		c.add(20,30,40);
		
	}
}