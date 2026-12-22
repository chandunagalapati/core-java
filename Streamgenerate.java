package Day6;
import java.util.stream.*;
public class Streamgenerate {
	public static void main(String[] args) {
		Stream.generate(()->"chandu")
		.limit(4).forEach(System.out::println);
	}

}
