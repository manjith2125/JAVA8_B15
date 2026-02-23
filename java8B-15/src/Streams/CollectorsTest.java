package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.IntSummaryStatistics;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.LongSummaryStatistics;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CollectorsTest {
	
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
		
		//-------------toList()---------------------------------
		
		List<Employee> JavaEmpList=list.stream().filter(x-> x.dept.equalsIgnoreCase("java")).collect(Collectors.toList());
		
		//-------------toSet()---------------------------------
		
		Set<String> depts=list.stream()
					//.map(x-> x.dept)
					.map(Employee::getDept)
					.distinct()
					.collect(Collectors.toSet());
		System.out.println(depts);
		
		System.out.println("====================");
		//-------------toMap()---------------------------------
		
Map<Integer, String> map1=list.stream()
					.collect(Collectors.toMap(Employee::getId, Employee::getName));
					//.collect(Collectors.toMap(x->x.id, x-> x.name));
System.out.println(map1);

System.out.println("====================");

// Collects the data of employee based on Id.. "Function.identity()"
Map<Integer, Employee> EmpMap=list.stream().collect(Collectors.toMap(Employee::getId, Function.identity()));

System.out.println(EmpMap);
System.out.println("====================");
Map<String, Long> counting=list.stream().collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));
System.out.println(" Count of each dept ::"+counting);
		//--------------------toCollection()-----------------------------
System.out.println("=============");
// Converting list into linkedList using "ToCollections"
	LinkedList<Employee> LinkedList=list.stream()
				//.collect(Collectors.toCollection(()-> new LinkedList<Employee>()));
				  .collect(Collectors.toCollection(LinkedList::new));
	
	System.out.println(LinkedList);
	
	System.out.println("================");
	//------------------------toJoining()--------------------------
	// Using Delimiter we can join the data in a single line... 
	String names=list.stream()
				.map(Employee::getName)
				.collect(Collectors.joining("|"));
	System.out.println(names);
	
	System.out.println("================");
	
	// ----------------------Counting-------------------------------
	Long javaDeptCount=list.stream()
				.filter(x->x.getDept().equalsIgnoreCase("java"))
				.collect(Collectors.counting());
	System.out.println("JavaDeptCount ::"+javaDeptCount);
	
	System.out.println("========================");
	
	// ---------------CollectingAndThen------------------------------
	//Here we are converting map to LinkedHashMap..
	LinkedHashMap<Integer, Employee> LinkedHashMap=list.stream()
				.collect(Collectors.collectingAndThen
						(Collectors.toMap(Employee::getId, Function.identity()), LinkedHashMap::new ));
	
	Set<Employee> LinkedHashSet=list.stream()
				.collect(Collectors.collectingAndThen
						(Collectors.toSet(), LinkedHashSet::new));
	
	// -------------------MaxBy & MinBy--------------------------
	
	Optional<Integer> max1=list.stream()
				.map(Employee::getSalary)
				.collect(Collectors.maxBy(Comparator.naturalOrder()));
	
	Optional<Integer> min2=list.stream()
			.map(Employee::getSalary)
			.collect(Collectors.minBy(Comparator.naturalOrder()));
	
	
	// ----------------SummingInt ,SummingLong, SummingDouble--------------------------
	
	Double sum=list.stream()
				.map(Employee::getSalary)
				.collect(Collectors.summingDouble(x->x));
	
	Integer sum1=list.stream()
			.map(Employee::getSalary)
			.collect(Collectors.summingInt(x->x));
	
	Long sum2=list.stream()
			.map(Employee::getSalary)
			.collect(Collectors.summingLong(x->x));
	System.out.println(sum2);
	System.out.println("=============");
	
	
	//--------AveragingInt, AveragingDouble,AveragingLong-------------------------------
	
	Double avg=list.stream()
				.map(Employee::getSalary)
				.collect(Collectors.averagingDouble(x->x));
	
	Double avg1=list.stream()
				.map(Employee::getSalary)
				.collect(Collectors.averagingLong(x->x));
	Double avg2=list.stream()
				.map(Employee::getSalary)
				.collect(Collectors.averagingInt(x->x));
	
	
	System.out.println("Average salary of all employee::"+avg2);
	
System.out.println("===========");
	
	//----------------------------SummirizingInt, SummirizingDouble, SummirizingLong----------------
	
	
DoubleSummaryStatistics dss=list.stream()
			.map(Employee::getSalary)
			.collect(Collectors.summarizingDouble(x->x));


IntSummaryStatistics dss1=list.stream()
			.map(Employee::getSalary)
			.collect(Collectors.summarizingInt(x->x));

LongSummaryStatistics dss2=list.stream()
.map(Employee::getSalary)
.collect(Collectors.summarizingLong(x->x));


//System.out.println(dss);

System.out.println("min:"+dss.getMin());
System.out.println("max:"+dss.getMax());
System.out.println("Avg:"+dss.getAverage());
System.out.println("count:"+dss.getCount());
System.out.println("sum:"+dss.getSum());

// ----------------------------------- GroupingBy-----------------------------
// We can get the data of java employee.. like java employye id , name , salary...etc
// We can use it for our required results based on our required input..
Map<String, List<Employee>> DeptMap=list.stream()
			.collect(Collectors.groupingBy(Employee::getDept));
System.out.println(DeptMap);
System.out.println("=============");

Map<String, Long> group=list.stream()
			.collect(Collectors.groupingBy(Employee::getDept, Collectors.counting()));

System.out.println("No of employees in each Dept::"+group);


System.out.println("=============");
//-----------------PartitioningBy-----------------------------


Map<Boolean, List<Employee>> DeptMap1=list.stream()
			.collect(Collectors.partitioningBy(x->x.getSalary()>150000));


	System.out.println(DeptMap1);
	
	
Map<String, Double> DeptAvg=list.stream()
			.collect(Collectors.groupingBy(Employee::getDept, Collectors.averagingDouble(Employee::getSalary)));
			
		System.out.println("Department wise Avg Salary is ::"+DeptAvg);	
					
	
	
		//for(Entry<String, String>entry:map.entrySet())  
		// map1
	
	
//	for(Entry<Integer, String>entry:map1.entrySet()) {
//		
//		
//		 System.out.println("KEY VALUE  ::"+entry.getKey()+"  NAME  ::"+entry.getValue());
//		 
//		 
//	}
	
	
	map1.entrySet().stream().forEach(System.out::println);
	
	
	}

}
