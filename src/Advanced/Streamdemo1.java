package Advanced;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Streamdemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// change stream to any listing by using collect()
		List<String> ls =Stream.of("Aslam","Arshiya","Arhaan","Baru","Aafreen").filter(s -> s.startsWith("A")).collect(Collectors.toList());
		// to print first name
	//	System.out.println(ls.get(0));
		List<Integer> numbers = Arrays.asList(3,2,7,3,4,8,9,4);
		// to print unique number
		// sort the array
	//	numbers.stream().distinct().sorted().forEach(s -> System.out.println(s));
		// to print the 3rd number, then change it to List
		List<Integer> ls1= numbers.stream().distinct().sorted().collect(Collectors.toList());
				System.out.println(ls1.get(3));

	}

}
