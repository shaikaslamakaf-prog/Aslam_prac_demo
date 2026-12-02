package Advanced;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import org.testng.Assert;

public class Streamdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> names1 = new ArrayList<String>();
		names1.add("Shameem");
		names1.add("Amzad");
		names1.add("Akram");
		names1.add("Gulzar");
		names1.add("Shamsheer");
		// to convert into ArrayList
		List<String> names = Arrays.asList("Aslam","Arshiya","Arhaan","Baru","Aafreen");
		//1. convert arraylist into stream
		//2. Apply filter by using lamda expression
		//3. terminal operation to print output -- without teminal operation output wont print
		Long c = names.stream().filter(s -> s.startsWith("A")).count();
	//	System.out.println(c);
		// instead of using arrayList, directky we can use stream 
		Long d=Stream.of("Aslam","Arshiya","Arhaan","Baru","Aafreen").filter(s -> s.startsWith("A")).count();
		
	//	System.out.println(d);
		// print all the names in arrayList which has length > 4
	//	names.stream().filter(s ->s.length()>4).forEach(s ->System.out.println(s));
		// to print only few names
	//	names.stream().filter(s ->s.length()>4).limit(2).forEach(s ->System.out.println(s));
		// map is used to manipulate the stream
		// to print in upper case
	//	names.stream().filter(s ->s.endsWith("a")).limit(2).map(s -> s.toUpperCase()).forEach(s ->System.out.println(s));
		// to print the names in uppercase and sorted
	//	names.stream().filter(s -> s.startsWith("A")).sorted().map(s -> s.toUpperCase()).forEach(s ->System.out.println(s));
      // merging 2 lists -- concat()
		Stream<String> newstream = Stream.concat(names1.stream(), names.stream());
	//	newstream.sorted().forEach(s -> System.out.println(s));
		// to search any text and if found return boolean value
		Boolean flag= newstream.anyMatch(s ->s.equalsIgnoreCase("Baru"));
		System.out.println(flag);
		Assert.assertTrue(flag);
		
	}

}
 