package com.functional;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamAPI {
	public static void main(String[] args) {
		
	
	
	List<Integer> list = Arrays.asList(1,2,3,4,5,6);
//	Stream<Integer> stream = list.stream();
//	
//	stream.filter(i->(i%2==0)).forEach(System.out::println);
	
	list.stream().map(i->i*i).forEach(System.out::println);
//	
//	List<Integer> oddNumbers = list.stream().filter(i->(i%2!=0)).toList(); // storing odd Numbers in another List
//	oddNumbers.forEach(System.out::println);
	
	List<String> name = Arrays.asList("Anagha", "Vignesh","Sudeep");
//	name.stream()
//	.filter(Name->Name
//			.startsWith("A"))
//			.forEach(System.out::println);
//	
//	name.stream()
//		.map(n->n.toUpperCase()).forEach(System.out::println);  // map used to convert one stream to another stream   
//	
	
	name.stream()
	.filter(N -> N.startsWith("V"))
					.map(n->n.toUpperCase())
					.forEach(System.out::println);
	
					

//	Stream<String> strm = name.stream();
	
	
	}
}
