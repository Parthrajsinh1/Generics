package com.generics.lowerbound;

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

public class LowerBounded {
	
	public static void display(Box<? super Double> b) { // LowerBound
		System.out.println(b.getObj());
	}

	public static void main(String[] args) {
		
		Box<Double> b1 = new Box<>(11.22);
		display(b1);
		
		Box<String> b2 = new Box<>(new String("pop"));
		//display(b2);
		
		//it can take any input but
		//it will only display number or its sup-class
	}

}
