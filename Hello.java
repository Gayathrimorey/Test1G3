package com.javaintro;

public class Hello {
	{
		System.out.println("Static Block");
	}

	static public void main(String[] main) {
		Hello h = new Hello();
		System.out.println("Main");
		

	}
	static {
		System.out.println("Instance Block");
	}

}
