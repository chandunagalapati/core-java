package java8;
interface j{
	int l(int a,int b);
}
public class Lwe {
public static void main(String[] args) {
	j h=(a,b)-> a/b;;
	System.out.println("output : "+h.l(100,5));
}
}
