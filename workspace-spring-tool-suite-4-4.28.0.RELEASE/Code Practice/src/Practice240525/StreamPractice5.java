package Practice240525;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPractice5 {
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee("Bablu", 300000),
				new Employee("Kavi", 450000),
				new Employee("Ravi", 250000),
				new Employee("Jana", 72000),
				new Employee("Rana", 20000));
		List<String> result = getEmployeeSalaries(employees);
		System.out.println(result);
	}

	private static List<String> getEmployeeSalaries(List<Employee> employees) {
		return employees.stream()
				.filter(emp -> emp.salary>100000)
				.map(emp -> emp.name.toUpperCase())
				.collect(Collectors.toList());
	}

}
