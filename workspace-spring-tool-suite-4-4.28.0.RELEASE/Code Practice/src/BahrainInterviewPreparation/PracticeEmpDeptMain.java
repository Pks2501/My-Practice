package BahrainInterviewPreparation;

import java.util.*;
import java.util.Map;
import java.util.stream.Collectors;

public class PracticeEmpDeptMain {

	public static void main(String[] args) {
		List<PracticeEmployee> employees = List.of(new PracticeEmployee("Alice", "Engineering", 90000, 6),
				new PracticeEmployee("Bob", "Engineering", 95000, 7), 
				new PracticeEmployee("Charlie", "HR", 70000, 4),
				new PracticeEmployee("Diana", "HR", 72000, 6), 
				new PracticeEmployee("Eve", "Engineering", 88000, 3),
				new PracticeEmployee("Frank", "HR", 75000, 6));

		Map<String, PracticeDepartment> summary = getAverageEmpSalaries(employees);
		summary.forEach((dept, deptSummary) ->
		System.out.println(dept + " → " + deptSummary)
		);
	}

	private static Map<String, PracticeDepartment> getAverageEmpSalaries(List<PracticeEmployee> employees) {
		if (employees == null || employees.isEmpty()) {
			throw new ArithmeticException("Employee List should not be null");
		}
		return employees.stream().filter(em -> em.getYearsOfExperience()>5)
				.collect(Collectors.groupingBy(em -> em.getDepartment(),
						Collectors.collectingAndThen(Collectors.toList(),
								empList -> {
									double avgSalary = empList.stream().mapToDouble(em -> em.getSalary()).average().orElse(0.0);
									
									List<String> names = empList.stream().map(em -> em.getName()).collect(Collectors.toList());
														
											return new PracticeDepartment(avgSalary,names);
							
							
							
						})));
                

	}
}
