package Day6;
import java.io.*;
public class checkedexception {
public static void main(String[] args) {
	try {
	FileReader f=new FileReader("Student : txt");
	System.out.println("file open by chandu");
	f.close();
	}
		
	catch(IOException e) {
		System.out.println(e.getMessage());
	}
	
}
	
	
	
}
