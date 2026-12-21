package java8;
import java.util.function.Predicate;
public class Fpre {

	public static void main(String[] args) {
		Predicate<Integer> r=mar -> mar>=35;
		System.out.println("chandu : "+r.test(36));
		
	}
}
