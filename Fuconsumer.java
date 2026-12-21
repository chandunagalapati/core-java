package java8;
import java.util.function.Consumer;
public class Fuconsumer {
	
	public static void main(String[] args) {
		Consumer<String> k=name->System.out.println("student "+name);
		k.accept("candu");
		
		
	}

}
