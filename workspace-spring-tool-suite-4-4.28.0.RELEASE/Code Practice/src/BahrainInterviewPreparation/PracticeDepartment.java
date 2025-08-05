package BahrainInterviewPreparation;

import java.util.List;

public class PracticeDepartment {

	private final double averageSalary;
	private final List<String> employeeNames;

	public PracticeDepartment(double averageSalary, List<String> employeeNames) {
		this.averageSalary = averageSalary;
		this.employeeNames = List.copyOf(employeeNames);
	}

	public double getaverageSalary() {
		return averageSalary;

	}

	public List<String> getemployeeNames() {
		return employeeNames;

	}

	@Override
	public String toString() {
		return "Average Salary; " + averageSalary + ", Employees: " + employeeNames;

	}

}
