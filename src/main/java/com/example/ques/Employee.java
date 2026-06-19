package com.example.ques;

import java.util.Objects;

public class Employee  implements Comparable<Employee>{
	
	private int id;
	private int managerId;
	private String name;
	private int salary;
	private String city;
	private String dept;
	
	
	
	
	public Employee(int id, int managerId, String name, int salary, String city, String dept) {
		super();
		this.id = id;
		this.managerId = managerId;
		this.name = name;
		this.salary = salary;
		this.city = city;
		this.dept = dept;
	}



	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDept() {
		return dept;
	}


	public void setDept(String dept) {
		this.dept = dept;
	}


	public int getManagerId() {
		return managerId;
	}


	public void setManagerId(int managerId) {
		this.managerId = managerId;
	}


	public int getSalary() {
		return salary;
	}


	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	


	public String getCity() {
		return city;
	}



	public void setCity(String city) {
		this.city = city;
	}



	@Override
	public int hashCode() {
		return Objects.hash(city, dept, id, managerId, name, salary);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return Objects.equals(city, other.city) && Objects.equals(dept, other.dept) && id == other.id
				&& managerId == other.managerId && Objects.equals(name, other.name) && salary == other.salary;
	}



	@Override
	public String toString() {
		return "Employee [id=" + id + ", managerId=" + managerId + ", name=" + name + ", salary=" + salary + ", city="
				+ city + ", dept=" + dept + "]";
	}



	@Override
	public int compareTo(Employee o) {
		return Integer.compare(this.salary, o.salary);
	}

	
	


	


	
	
	
	
	

}
