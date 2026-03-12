package javaStreams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ConvertIntoStreams {
	
	public static void main(String[] args) {
		
		int[] primitiveArr = {1,2,3,4};
		
		Integer[] wrapper = {45,23,89};
		
		List<Integer> clctn = Arrays.asList(10,11,12);
		
		final IntStream intStream = Arrays.stream(primitiveArr);
		intStream.forEach(System.out::println);
		
		System.out.println("--------------------");
		
		final Stream strm2 = Stream.of(wrapper);
		strm2.forEach(System.out::println);
		
		System.out.println("--------------------");

		clctn.stream()
				.forEach(System.out::println);
		
		
		
	}

}
