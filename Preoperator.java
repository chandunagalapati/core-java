package java8;
import java.util.function.Predicate;
public class Preoperator {
public static void main(String[] args) {
	Predicate<Integer> n=l->l>10;
	Predicate<Integer> k=l->l<20;
	System.out.println(n.and(k).test(18));

	System.err.println(n.or(k).test(28));
	System.out.println(n.negate().test(100));
}
}
