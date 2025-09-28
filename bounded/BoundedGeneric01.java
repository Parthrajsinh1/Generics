package com.generics.bounded;

class Box<T extends Number>{ //-> set boundry
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}
}

public class BoundedGeneric01 {

	public static void main(String[] args) {
		
		Box<Integer> b1 = new Box<Integer>();
		b1.setObj(11);
		System.out.println(b1.getObj());
		
		//Box<String> b2 = new Box<String>();
		
		//we can only use number class or its sub class.
	}

}
