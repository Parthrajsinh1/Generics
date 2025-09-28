package com.generics.classtype;

import java.sql.Date;

class Box<T>{ //-> T can be any type.
	
	private T obj;
	
	public void set(T obj) {
		this.obj = obj;
	}
	
	public T get() {
		return obj;
	}
	
	
}

public class Program0 {

	public static void main(String[] args) {
		
		Box<Integer> b1 = new Box<Integer>();
		b1.set(11);
		System.out.println(b1.get());
		
		Box<String> b2 = new Box<String>();
		b2.set("pop");
		System.out.println(b2.get());
		
		Box<Date> b3 = new Box<Date>();
		b3.set(new Date(0));
		System.out.println(b3.get());

	}

}
