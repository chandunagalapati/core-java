package Day7;

public class Cmultiplecatch {
	int c;
public static void main(String[] args) {
	try{
		int a=10;
		int b=2;
		int c=a/b;
		System.out.println(c);
	int [] arr= {10,20,30,40};
System.out.println(arr[5]);

}
catch(ArithmeticException e) {
	System.out.println("Arithematic error");
}
catch(ArrayIndexOutOfBoundsException e) {
	System.out.println(e.getMessage());
}
catch(Exception e) {
	System.out.println(e.getMessage());
}




}}

