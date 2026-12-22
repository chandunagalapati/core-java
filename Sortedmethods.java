package Day6;
import java.util.*;
public class Sortedmethods {
public static void main(String[] args) {
	List<Integer> k=Arrays.asList(2,7,9,3,6,0,11);
	k.stream().sorted().forEach(System.out::println);
	System.out.println("\n");
	k.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);







}




}
