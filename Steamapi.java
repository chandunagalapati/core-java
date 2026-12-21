package java8;
import java.util.*;
public class Steamapi {
public static void main(String[] args) {
	

	List<Integer> name=Arrays.asList(10,20,30,40,50,60);
	name.stream().filter(n->n>21).forEach(System.out::println);
	}
	
	
	
}
