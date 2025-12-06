package com.cjc.app;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import com.cjc.app.model.Employee;
import com.cjc.app.repository.EmployeeRepository;

@SpringBootApplication
public class Application {
	
	//CRUD :
	// C : --> create :
	//save() : insert single record in DB.
	// save method will perform both operation insert and update.
	//It is called as upsert metohd.
	// if record is not available in DB it will perform insert operation.
	// if record is available in DB it will perform update operation.
	
	//saveAll(Collection c) : Insert Multiple Data
	
	//R : --> retrive :
	//findById(id);
	//findAllById(Collection);
	//findAll();
	
	//Miscellaneous :
	//count() :
	//existById() :
	
	//D :
	// deleteById() :
	//deleteAllById(ids);
	//deleteAll();
	//delete(Employee);
	//deleteAll(List<Employee>);
	
	

	public static void main(String[] args) {
		
		ConfigurableApplicationContext context = SpringApplication.run(Application.class, args);
		
		EmployeeRepository employeeRepository = context.getBean("employeeRepository" , EmployeeRepository.class);

	     
	}

	private static void updateData(EmployeeRepository employeeRepository) {
		
		Employee e = new Employee();
		
		e.setEid(7);
		e.setFirstName("Virat");
		e.setLastName("Kohli");
		e.setDesignation("Developer");
		e.setSalary(75000);
		
		employeeRepository.save(e);
	}

	private static void deleteAll(EmployeeRepository employeeRepository) {
		
		//employeeRepository.deleteById(1);
		
        //List<Integer> emplist = Arrays.asList(2,3,4);
        //employeeRepository.deleteAllById(emplist);
		
		 employeeRepository.deleteAll();
	}

	private static void countandexistMethods(EmployeeRepository employeeRepository) {
		
		long count = employeeRepository.count();
        
        System.out.println("Total Numbers Of DB : "+count);
        
        boolean flag = employeeRepository.existsById(2);
        
        if(flag) {
        	System.out.println("Record Is Available");
        }
        else {
			System.out.println("Record Is Not Available");
		}
	}

	private static void getAllData(EmployeeRepository employeeRepository) {
		
		List<Employee> emplist = (List<Employee>) employeeRepository.findAll();
		
		for(Employee emp : emplist) {
			System.out.println("Employee Id : "+emp.getEid());
			System.out.println("Employee First Name : "+emp.getFirstName());
			System.out.println("Employee Last Name : "+emp.getLastName());
			System.out.println("Employee Designation : "+emp.getDesignation());
			System.out.println("Employee Salary : "+emp.getSalary());
			System.out.println("*****************");
		}
	}

	private static void getMultipleData(EmployeeRepository employeeRepository) {
		
		List<Integer> ids = Arrays.asList(2,5,4,1);
		
		List<Employee> emplist = (List<Employee>) employeeRepository.findAllById(ids);
		
		for(Employee emp : emplist) {
			System.out.println("Employee Id : "+emp.getEid());
			System.out.println("Employee First Name : "+emp.getFirstName());
			System.out.println("Employee Last Name : "+emp.getLastName());
			System.out.println("Employee Designation : "+emp.getDesignation());
			System.out.println("Employee Salary : "+emp.getSalary());
			System.out.println("*****************");
		}
	}

	private static void getSingleData(EmployeeRepository employeeRepository) {
		
		Employee emp = employeeRepository.findById(5).get();
		
		System.out.println("Employee Id : "+emp.getEid());
		System.out.println("Employee First Name : "+emp.getFirstName());
		System.out.println("Employee Last Name : "+emp.getLastName());
		System.out.println("Employee Designation : "+emp.getDesignation());
		System.out.println("Employee Salary : "+emp.getSalary());
	}
	 
	private static void insertMultipleData(EmployeeRepository employeeRepository) {
		
		Employee e1 = new Employee("Jane", "Foaster", "Tester", 50000);
		Employee e2 = new Employee("Jack", "Sparrow", "Manager", 80000);
		Employee e3 = new Employee("Harry", "Potter", "Tester", 70000);
		Employee e4 = new Employee("Tony", "Stark", "Manager", 80000);
		Employee e5 = new Employee("Steve", "Rogers", "Sr Manager", 90000);
		
//		List<Employee> emplist = new ArrayList<Employee>();
//		
//		emplist.add(e1);
//		emplist.add(e2);
//		emplist.add(e3);
//		emplist.add(e4);
//		emplist.add(e5);
		
		List<Employee> emplist = Arrays.asList(e1, e2, e3, e4, e5);
		
		employeeRepository.saveAll(emplist);
	}
		
	private static void insertSingleRecord(EmployeeRepository employeeRepository) {
		
		Employee emp1 = new Employee();
		
		emp1.setFirstName("SAHIL");
		emp1.setLastName("GURAV");
		emp1.setDesignation("Developer");
		emp1.setSalary(45000);
		
		employeeRepository.save(emp1);
	}
}
