package javaStreams.IntermediateOperations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class SortedExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {13,74,3,8,15};
		List<Integer> li = Arrays.stream(arr)
			.sorted()
			.boxed()
			.collect(Collectors.toList());

		System.out.println(li);
		
		String[] words = {"abc","abcd","aaaaaa","a"};
		List<String> strs=Stream.of(words)
			.sorted(Comparator.comparingInt(String::length).reversed())
			.collect(Collectors.toList());
		System.out.println(strs);
	}

}
