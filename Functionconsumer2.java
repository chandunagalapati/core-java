package java8;
import java.util.function.Consumer;
public class Functionconsumer2 {
	public static void main(String[] args) {
		Consumer<String> k=n->System.out.println(n);
		Consumer<Integer> l=m->System.out.println(m);
		k.accept("chandu");
		l.accept(1423);
		
		
		
	}
	
	
	
	
	

}
