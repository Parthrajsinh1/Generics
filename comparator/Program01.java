package com.generics.comparator;

import java.util.Comparator;

class Employee {
	int id;
	String name;
	double salary;

	public Employee() {

	}

	public Employee(int id, String name, double salary) {

		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

}


//to use comparator we need whole new class and in that class we need to implement compare method

class empComparator implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
			
			if(o1.salary>o2.salary)
				return 1;
			else if(o1.salary<o2.salary)
				return -1;

		return 0;
	}
	
}

public class Program01 {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1,"pop",10000);
		Employee e2 = new Employee(2, "bob", 110000);
		
		//to use compare method we need to create obj of that method
		
		empComparator c = new empComparator();
		if(c.compare(e1, e2)>0)
			System.out.println("e1 is greater");
		else if(c.compare(e1, e2)<0)
			System.out.println("e2 is greater");
		else
			System.out.println("Both are same");
		
	}

}
