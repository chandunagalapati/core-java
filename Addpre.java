package java8;
import java.util.function.Predicate;
public class Addpre{

	public static void main(String[] args) {
		Predicate<Integer> r=mar -> mar>=35;
		Predicate<Integer> k=mar -> mar<=100;
		System.out.println(r.and(k).test(70));
		
	}
}
