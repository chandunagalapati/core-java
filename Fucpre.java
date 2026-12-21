package java8;
import java.util.function.Predicate;
public class Fucpre {

	public static void main(String[] args) {
		Predicate <Integer> checkE=n->n%2==0;
		System.out.println(checkE.test(200));
		System.out.println(checkE.test(209));
	}
	
}
