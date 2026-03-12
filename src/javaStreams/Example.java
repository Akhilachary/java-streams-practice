package javaStreams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Example {

	public static void main(String[] args) {
		
		//1 creating list
		List<Integer> li = Arrays.asList(1,2,3,4,3,2,1,2,2,2,7,5);
		
		//2 creating stream from list
		Stream<Integer> stream1 = li.stream();
		
		//we cannot use streams twice 
//		stream1.forEach(n->System.out.println(n));
		
		//3 creating stream2 from stream1 -> means distinct numbers
		Stream<Integer> stream2 = stream1.distinct();
//		stream2.forEach(n->System.out.println(n));
		
		
		Stream<Integer> stream3 = stream2.map(x->x*2);
//		stream3.forEach(n->System.out.println(n));
		
		Stream<Integer> stream4 = stream3.sorted(Comparator.reverseOrder());
//		stream4.forEach(n->System.out.println(n));
		
		
		int sum = stream4.reduce(0, (a,b)->a+b);
		System.out.println(sum);
		
		
		
		
	}
}
