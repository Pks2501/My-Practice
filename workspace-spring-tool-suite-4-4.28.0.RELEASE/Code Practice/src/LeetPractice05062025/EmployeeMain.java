package LeetPractice05062025;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeMain {
	public static void main(String[] args) {
		List<Employee> employees = List.of(
			    new Employee("Alice", "Engineering", 85000),
			    new Employee("Bob", "Engineering", 95000),
			    new Employee("Charlie", "HR", 65000),
			    new Employee("Diana", "HR", 70000),
			    new Employee("Eve", "Sales", 72000)
			);
		Map<String,String> result = getEmployeeMain(employees);
		System.out.println(result);
		
	}

	private static Map<String, String> getEmployeeMain(List<Employee> employees) {
		return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.collectingAndThen(
                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                topEmp -> topEmp.get().getName()
                )
				));
	}


}
