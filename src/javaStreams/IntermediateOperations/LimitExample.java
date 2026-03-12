package javaStreams.IntermediateOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class LimitExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> li = Arrays.asList(1,2,3,45,3);
		
		li.stream()
		.limit(2)
		.forEach(System.out::println);
		
		
		
	}

}
