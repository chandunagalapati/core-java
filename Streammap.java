package Day6;
import java.util.*;
public class Streammap {
public static void main(String[] args) {
	List<String> n=Arrays.asList("CHANDU","JEEVI");
	n.stream().map(String::toLowerCase).forEach(System.out::println);
}
}
