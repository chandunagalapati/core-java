package java8;
import java.util.stream.*;

public class Streamof {
public static void main(String[] args) {
	Stream<String>  n=Stream.of("chandu","varma");
	n.forEach(System.out::println);
}
}
