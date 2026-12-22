package Day6;
import java.util.*;
public class Distinct {
public static void main(String[] args) {
	List<Integer> k=Arrays.asList(10,20,30,10,20);
	k.stream().distinct().forEach(System.out::println);
}
}
