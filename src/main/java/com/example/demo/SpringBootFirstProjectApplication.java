package com.example.demo;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootFirstProjectApplication {
	public static void main(String[] args) {
		ConfigurableApplicationContext cn;
		cn = SpringApplication.run(SpringBootFirstProjectApplication.class, args);
		EmployeeService empService = cn.getBean("empService", EmployeeService.class);
		Scanner sc = new Scanner(System.in);
		do {
			
			System.out.println("1:Add employee");
			System.out.println("2:view employee");
			System.out.println("3:delete employee");
			System.out.println("Enter your choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				sc.nextLine();
				System.out.println("Enter name id and salary");
				String name = sc.nextLine();
				int id = sc.nextInt();
				int salary = sc.nextInt();
				Employee e = new Employee();
				e.setId(id);
				e.setName(name);
				e.setSal(salary);
				boolean b = empService.isAddNewEmployee(e);
				if (b) {
					System.out.println("Employee data save");
				} else {
					System.out.println("Employee data not save");
				}
				break;
				
				
			case 2:

			    List<Employee> list = empService.getAllEmployees();

			    if (list.size() > 0) {

			        for (int i = 0; i < list.size(); i++) {

			            Employee emp = list.get(i);

			            System.out.println(emp.getId() + " " + emp.getName() + " " + emp.getSal());
			        }

			    } else {
			        System.out.println("No data found");
			    }

			    break;
				
			case 3:
				
				System.out.println("Enter employee ID to delete:");
			    int deleteId = sc.nextInt();
			    boolean isDeleted = empService.deleteEmployeeById(deleteId);

			    if (isDeleted) {
			        System.out.println("Employee deleted successfully");
			    } else {
			        System.out.println("Employee not found");
			    }

			    break;
				
			}
		} while (true);
	}
}