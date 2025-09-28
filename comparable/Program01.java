package com.generics.comparable;


//to use comparable we need to implements it in the class where it is compared !
//and after implement it , it has mehtod called compareTo it need implementation
class Employee implements Comparable<Employee>{  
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
	public int compareTo(Employee o) {
		
		if(this.salary>o.salary)
			return 1;
		else if(this.salary<o.salary)
			return -1;
		return 0;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

}

public class Program01 {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1,"pop",30000);
		Employee e2 = new Employee(2, "bob", 20000);
		
		if(e1.compareTo(e2)>0)
			System.out.println("e1 is greater");
		else if(e1.compareTo(e2)<0)
			System.out.println("e2 is greater");
		else
			System.out.println("Same both");
		
	}

}
