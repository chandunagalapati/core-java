package Day3;
interface Calculater{
	double add();
	double sub();
	double mul();
}
class Are implements Calculater{
	public	void add(double a,double b) {
	System.out.println(a+b);
}
	public void sub(double c,double d) {
		System.out.println(c-d);
	}
	public void mul(double e,double f) {
		System.out.println(e*f);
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
 public class Cal{
	 public static void main(String[] args) {
		 Are a=new Are();
		 a.add(2,7);
		 a.sub(9,8);
		 a.mul(9,9);
		 
	 }
	
}