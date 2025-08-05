package StartPractice090725;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeMain {
	public static void main(String[] args) {
		List<Employee> input = List.of(new Employee("Alice", "IT", 95000),
			    new Employee("Bob", "HR", 75000),
			    new Employee("Charlie", "Finance", 80000),
			    new Employee("David", "IT", 87000),
			    new Employee("Eve", "HR", 72000),
			    new Employee("Frank", "Finance", 92000),
			    new Employee("Grace", "IT", 99000));
		Map<String,Optional<Employee>> output = getEmployeeMain(input);
		output.forEach((dept, emp) -> 
        System.out.println(dept + " -> " + emp.get()));
	}

	private static Map<String, Optional<Employee>> getEmployeeMain(List<Employee> input) {
		return input.stream()
				.collect(Collectors.groupingBy(
						Employee::getDepartment,
						Collectors.maxBy(Comparator.comparing(Employee::getSalary))
						));
	}

}
