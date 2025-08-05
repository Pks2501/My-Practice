package LeetPractice04062025;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeMain {
	public static void main(String[] args) {
		List<Employee> employees = List.of(new Employee("Alice", "Engineering", 80000),
				new Employee("Bob", "Engineering", 85000), 
				new Employee("Charlie", "HR", 50000),
				new Employee("Diana", "HR", 55000), 
				new Employee("Eve", "Marketing", 60000));

		Map<String, Double> averageSalary = getEmployeeMain(employees);
		System.out.println("Total employees: " + employees.size());
		employees.forEach(e -> System.out.println("Dept: " + e.getDepartment() + ", Salary: " + e.getSalary()));
		System.out.println(averageSalary);
	}

    private static Map<String, Double> getEmployeeMain(List<Employee> employees) {
        return employees.stream()
            .filter(e -> e.getDepartment() != null)
            .collect(Collectors.groupingBy(
                Employee::getDepartment,
                Collectors.averagingDouble(Employee::getSalary)
            ));
    }
}
