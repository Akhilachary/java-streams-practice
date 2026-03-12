package javaStreams.IntermediateOperations;

import java.util.stream.Stream;

public class MapExample {

	public static void main(String[] args) {
		String[] strs = {"abc","one","two"};
		
		Stream.of(strs).map(word -> word.toUpperCase()).forEach(System.out::println);
		
	}
}
