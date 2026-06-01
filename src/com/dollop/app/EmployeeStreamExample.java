package com.dollop.app;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

class Employee {
	int id;
	String name;
	int age;
	String gender;
	String department;
	double salary;

	public Employee(int id, String name, int age, String gender, String department, double salary) {
		this.id = id;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.department = department;
		this.salary = salary;
	}

	public String getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}

	public String getGender() {
		return gender;
	}

	public int getAge() {
		return age;
	}

	public String getName() {
		return name;
	}

}

public class EmployeeStreamExample {
	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(new Employee(1, "Akhilesh", 25, "Male", "IT", 50000),
				new Employee(2, "Ravi", 30, "Male", "HR", 40000), new Employee(3, "Neha", 28, "Female", "IT", 60000),
				new Employee(4, "Priya", 35, "Female", "Finance", 70000),
				new Employee(5, "Ankit", 40, "Male", "Finance", 80000),
				new Employee(6, "Sneha", 26, "Female", "HR", 45000));

		// 1️⃣ Average salary of each department
		Map<String, Double> avgSalaryByDept = employees.stream().collect(
				Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
		System.out.println("Average Salary by Department:");
		avgSalaryByDept.forEach((k, v) -> System.out.println(k + " : " + v));

		// 2️ Count employees in each department
		Map<String, Long> countByDept = employees.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

		System.out.println("\nEmployee Count by Department:");
		countByDept.forEach((k, v) -> System.out.println(k + " : " + v));

		// 3️ Average age by gender
		Map<String, Double> avgAgeByGender = employees.stream()
				.collect(Collectors.groupingBy(Employee::getGender, Collectors.averagingInt(Employee::getAge)));

		System.out.println("\nAverage Age by Gender:");
		avgAgeByGender.forEach((k, v) -> System.out.println(k + " : " + v));

		// 4️⃣ Highest salary employee
		Employee maxSalaryEmp = employees.stream().max(Comparator.comparing(Employee::getSalary)).get();
		System.out.println("\nHighest Salary Employee:");
		System.out.println(maxSalaryEmp.getName() + " : " + maxSalaryEmp.getSalary());

		// 5️ Employees whose salary > 50000
		System.out.println("\nEmployees with salary > 50000:");
		employees.stream().filter(e -> e.getSalary() > 50000).map(Employee::getName).forEach(System.out::println);

	}

}
