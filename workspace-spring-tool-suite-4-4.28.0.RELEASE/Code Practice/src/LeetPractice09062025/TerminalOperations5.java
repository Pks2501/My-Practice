package LeetPractice09062025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TerminalOperations5 {
	public static void main(String[] args) {
		List<Employee> employees = List.of(
			    new Employee("Alice", "HR", 50000),
			    new Employee("Bob", "HR", 55000),
			    new Employee("Charlie", "IT", 70000),
			    new Employee("Diana", "IT", 75000),
			    new Employee("Eva", "Finance", 60000)
			);
		Map<String,Long> employeeCounts = getTerminalOperations5(employees);
		employees.forEach(emp -> System.out.println(emp.getName()));
		employeeCounts.forEach((Department,counts) -> {
			System.out.println("Department : " + Department + "Counts :" + counts);
		});
	}

	private static Map<String, Long> getTerminalOperations5(List<Employee> employees) {
		return employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
	}

}
