package com.generics.upperbound;

class Box<T>{
	private T obj;
	
	public Box(T obj) {
		
	}

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}
	
}

public class UpperBounded {
	
	public static void display(Box<? extends Number> b) { // UpperBound
		System.out.println(b.getObj());
	}

	public static void main(String[] args) {
		
		Box<Double> b1 = new Box<>(11.22);
		display(b1);
		
		Box<String> b2 = new Box<>(new String("pop"));
		//display(b2);
		
		//it can take any input but
		//it will only display number or its sub-class
	}

}
