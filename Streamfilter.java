package Day6;
import java.util.*;
public interface Streamfilter {
public static void main(String[] args) {
	List<Integer> k=Arrays.asList(10,11,12,13,14,15,16,17,18,19);
	k.stream().filter(n->n%2==0).forEach(System.out::println);
	
}
}
