import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class LeetCodingsss240525 {
	
	public static void main(String[] args) {
		List<Employees240525> employees = Arrays.asList(new Employees240525("Bablu", "civil", 95000),
				new Employees240525("Rajan", "Mech", 48000),
				new Employees240525("Pks", "IT", 37000),
				new Employees240525("Mathi", "Csc", 88000));
		
		Map<String,Double> result =  averageSalaryByDepartment(employees);
		System.out.println(result);
	}

	private static Map<String, Double> averageSalaryByDepartment(List<Employees240525> employees) {
		return employees.stream().collect(Collectors.groupingBy(emp -> emp.department,Collectors.averagingInt(emp -> emp.salary)));
	}

}
