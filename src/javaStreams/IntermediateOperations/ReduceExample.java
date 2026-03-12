package javaStreams.IntermediateOperations;

import java.util.stream.Stream;

public class ReduceExample {

	public static void main(String[] args) {
		
		Integer[] arr = {1,2,3,4};
		int sum = Stream.of(arr).reduce(0,(a,b)->a+b);
		System.out.println(sum);

	}

}
