package java8;
import java.util.function.Function;
public interface Funfi {
	public static void main(String[] args) {
		Function<Integer,Integer> k=l->l*l;
		System.out.println("output : "+k.apply(2));
		System.out.println(k.apply(8));
	}

}
