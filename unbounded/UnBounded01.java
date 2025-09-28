package com.generics.unbounded;

import java.sql.Date;

class Box<T>{
	private T obj;
public Box(T obj) {
	this.obj=obj;
}
	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}
}

public class UnBounded01 {

	//box class ref should be able to hold box of any type
	//for that you need unBounded parameter -> wildcard-> ?
	//we can print all ref without adding <?> but its is raw type !
	public static void display(Box<?> b) {
		System.out.println("Value - " +b.getObj() );
	}
	
	public static void main(String[] args) {
	
		Box<Integer> b1 = new Box<>(new Integer(10));
		display(b1);
		Box<String> b2 = new Box<>("POP");
		display(b2);
		Box<Date> b3 = new Box<>(new Date(0));
		display(b3);
		
	}

}
