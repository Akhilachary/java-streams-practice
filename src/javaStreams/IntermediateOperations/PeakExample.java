package javaStreams.IntermediateOperations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PeakExample {

	public static void main(String[] args) {

		Integer[] arr = {1,2,3,4,5};
		List<Integer> li = Arrays.stream(arr)
				.peek(System.out::println)
				.map(x->x*x)
				.peek(System.out::println)
			.collect(Collectors.toList());
		System.out.println("..");
	}

}
