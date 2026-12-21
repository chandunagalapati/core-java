package java8;
import java.util.function.Function;
public class Fumethod {
	public static void main(String[] args) {
		Function <Integer,Integer> k=l->l+10;
		Function<Integer,Integer> m=l->l*2;
		System.out.println(k.andThen(m).apply(5));
		System.out.println(k.compose(m).apply(5));
		
		
		
		
		
	}
	
	
	

}
