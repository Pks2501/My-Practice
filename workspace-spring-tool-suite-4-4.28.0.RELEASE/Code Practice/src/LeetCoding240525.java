import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class LeetCoding240525 {
	public static void main(String[] args) {
		List<Employee240525> employees = Arrays.asList(new Employee240525("Bablu", "Engineering", 95000),
				new Employee240525("Ravi", "Mechanical", 68500),
						new Employee240525("Kavin", "Engineering", 25000),
						new Employee240525("Vendhan", "Engineering", 98000));
		
		System.out.println(getEngineeringEmployeesSorted(employees));
	}

	private static List<String> getEngineeringEmployeesSorted(List<Employee240525> employees) {	
		return employees.stream()
				.filter(eng -> eng.department.equals("Engineering"))
				.sorted(Comparator.comparingInt((Employee240525 e) -> e.salary).reversed())
				.map(e -> e.name)
				.collect(Collectors.toList());
				
	}
	
	
}
