package com.generics.bounded;

interface shape{
	
}

class Rectangle implements shape{
	
}

class Circle implements shape{
	
}

class Boxx<T extends shape>{ //even for i/f keyword is same extends
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}
}

public class InterfaceClass {

	public static void main(String[] args) {
		
		Boxx<Rectangle> b1 = new Boxx<Rectangle>();
		Boxx<Circle> c1 = new Boxx<Circle>();
		Boxx<shape> s1 = new Boxx<shape>();
		
		//we can only implement extends shape or its sub-class.
		
	// not allowed->	Boxx<String>

	}

}
