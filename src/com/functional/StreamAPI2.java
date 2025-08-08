package com.functional;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class StreamAPI2 {
	String name, role;
	String salary;
	

	public StreamAPI2(String name, String role, String salary) {
		super();
		this.name = name;
		this.role = role;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "StreamAPI2 [name=" + name + ", role=" + role + ", salary=" + salary + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getRole() {
		return role;
	}
	
	public void setRole(String role) {
		this.role = role;
	}
	public String getname() {
		return name;
	}
	public void setSalary(String salary) {
		this.salary = String.valueOf(salary);
	}
	public String getsalary() {
		return salary;
	}


	public static void main(String[] args) {
		List<StreamAPI2> elist = Arrays.asList(
				new StreamAPI2("Vignesh", "Developer","600000"),
				new StreamAPI2("Sudeep", "Tester","500000"),
				new StreamAPI2("Malli", "Tester","400000"));
		
		StreamAPI2 emp = elist.stream()			
									.max(Comparator.comparing(StreamAPI2::getsalary))
									.orElseThrow();
		System.out.println("Higest Salary: ");
		System.out.println(emp);
		System.out.println("---------------------------------------------------------------------------------");
		
		System.out.println("Second Highest Salary");
		elist.stream()
					.sorted(Comparator.comparing(StreamAPI2::getsalary).reversed())
					.skip(1)
					.limit(1)
					.forEach(System.out::println);
		System.out.println("----------------------------------------------------------------------------------");
		

		System.out.println("Filtered by role 'Tester':");
		elist.stream()
			.filter(e -> e.role.equals("Tester"))
			.forEach(System.out::println);
		
		System.out.println("----------------------------------------------------------------------------------");

		System.out.println("\nSorted by name:");
		elist.stream()
			.sorted(Comparator.comparing(StreamAPI2::getname))
			.forEach(System.out::println);
		
		System.out.println("----------------------------------------------------------------------------------");
		
		System.out.println("FlatMap");
		
		List<String> developers = Arrays.asList("Sandesh","Ravi","Sharath","Vishwas");
		List<String> testers = Arrays.asList("Malli","Sudeep","Vignesh","Vaish", "Vignesh");
		
		List<List<String>> Employess = Arrays.asList(developers, testers);
		System.out.println(Employess);
		System.out.println("----------------------------------------------------------------------------------");
		
		List<String> elist1 = Employess
										.stream()
										.flatMap(List::stream)
										.toList();
		System.out.println(elist1);
		System.out.println("----------------------------------------------------------------------------------");
		
		System.out.println("Removing Duplicates");
		testers.stream()
						.distinct()
						.forEach(System.out::println);
		System.out.println("----------------------------------------------------------------------------------");
		
		
	}
}
