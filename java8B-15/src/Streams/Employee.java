package Streams;

import java.sql.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;

public class Employee {
	int id;
	String name;
	String dept;
	int salary;
	String city;

	public Employee(int id, String name, String dept, long salary, String city) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
		this.salary = (int) salary;
		this.city = city;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDept() {
		return dept;
	}

	public void setDept(String dept) {
		this.dept = dept;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", dept=" + dept + ", salary=" + salary + ", city=" + city
				+ "]";
	}

	public static void main(String[] args) {
		Employee e1 = new Employee(101, "Manjith", "Java", 150000, "Guntur");
		Employee e2 = new Employee(102, "Yaseen", "sql", 145000, "Guntur");
		Employee e3 = new Employee(103, "raju", "Java", 125000, "hyderabad");
		Employee e4 = new Employee(104, "gopi", "python", 100000, "hyderabad");
		Employee e5 = new Employee(105, "kumar", "devops", 130000, "Guntur");
		Employee e6 = new Employee(106, "santhosh", "devops", 120000, "banglore");
		Employee e7 = new Employee(107, "suresh", "Java", 110000, "chennai");
		Employee e8 = new Employee(108, "ramesh", "sql", 100000, "banglore");
		Employee e9 = new Employee(109, "banti", "Java", 120000, "chennai");

		List<Employee> list = Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9);
		list.stream().filter(x -> "Java".equals(x.dept)).map(x -> x.salary * 1.5).sorted().distinct().limit(5).skip(1)
				.forEach(x -> System.out.println(x));

		System.out.println("=====================================================");

		List<Double> list1 = list.stream().filter(x -> x.dept == "Java").map(x -> x.salary * 1.5)
				.collect(Collectors.toList());
		System.out.println("Hicked salary for Java::" + list1);

		System.out.println("============= min ================");

		OptionalInt min = list.stream().mapToInt(x -> x.salary).min();

		System.out.println("MIN::" + min.getAsInt());

		OptionalInt max = list.stream().mapToInt(x -> x.salary).max();

		System.out.println("max::" + max.getAsInt());

		System.out.println("============== count ================");

		long count = list.stream().count();

		System.out.println("count::" + count);

		System.out.println("============== sum ================");

		long sum = list.stream().mapToInt(x -> x.salary).sum();
		System.out.println("sum::" + sum);

		System.out.println("============= match operations================");

		boolean anymatch = list.stream().anyMatch(x -> x.salary > 10000);
		System.out.println(anymatch);

		boolean allmatch = list.stream().allMatch(x -> x.salary < 70000);
		System.out.println(allmatch);

		System.out.println("================ find=========================");

		Optional<Employee> findany = list.stream().findAny();

		System.out.println(findany.get());

		Optional<Employee> findfirst = list.stream().findFirst();
		System.out.println(findfirst.get());

		System.out.println("====================minimum================================");

		long min2 = list.stream().filter(x -> "Java".equalsIgnoreCase(x.dept)).mapToLong(x -> x.salary).min()
				.getAsLong();
		System.out.println("min salary of java dept::::" + min2);

		long max2 = list.stream().filter(x -> "java".equalsIgnoreCase(x.dept)).mapToLong(x -> x.salary).max()
				.getAsLong();
		System.out.println("Max salary of java dept ::" + max2);

		System.out.println("=======================SecondHighest salary=============================");

		
		  long jfwj=list.stream().filter(x-> "Java".equalsIgnoreCase(x.dept)).count();
		  System.out.println(jfwj);
		  
		 
		
		Map<String, Long> IndividualCount=list.stream().collect(Collectors.groupingBy(e -> e.dept, Collectors.counting()));
		System.out.println(IndividualCount);
		
		
		
		
	}

}
