package Practice23July2025;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeesMain {
	public static void main(String[] args) {
		List<Employee> employees = List.of(
			    new Employee("Alice", "HR", 75000),
			    new Employee("Bob", "HR", 82000),
			    new Employee("Charlie", "HR", 72000),
			    new Employee("David", "Finance", 90000),
			    new Employee("Eve", "Finance", 88000),
			    new Employee("Frank", "Finance", 92000),
			    new Employee("Grace", "IT", 70000),
			    new Employee("Heidi", "IT", 69000)
			);
		Map<String,List<Employee>> result = getEmployeesMain(employees);
		result.forEach((dept, emps) -> {
	            System.out.println(dept + " : " + emps);
	        });
	}

	private static Map<String, List<Employee>> getEmployeesMain(List<Employee> employees) {
		return employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment,
						Collectors.collectingAndThen(Collectors.toList(),employeeList -> employeeList.stream()
				.sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
				.limit(3)
				.collect(Collectors.toList())
			
		)));
	}

}
