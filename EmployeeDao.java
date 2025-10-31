package com.codegnan.dao;
import java.util.List;
import com.codegnan.Exception.EmployeeNotFoundException;
import com.codegnan.model.Employee;
	public interface EmployeeDao{
	void save(Employee employee);//create employee object
	List<Employee>findAll();//display all employees
	Employee findById(int id)throws EmployeeNotFoundException;//show the employee
	Employee update(Employee employee)throws EmployeeNotFoundException;
	void deleteById(int id)throws EmployeeNotFoundException;

}
