package java8;
interface l{
	int add(int a,int b);
}



public class Lamm {
	public static void main(String [] args) {
		l n=(a,b)->{
			return a+b;
			
		};
		System.out.println("output : "+n.add(100,50));
	}

}
