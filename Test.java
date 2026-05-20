package com.javaintro;

public class Test {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Object destroy");
	}
	Test link;
	public static void main(String[] args) {
		System.out.println("Main method started");
		Test t1 = new Test();
		Test t2 = new Test();
		
		t1.link = t2;
		t2.link = t1;
		
		t1=null;
		t2=null;

	System.gc();
	}
}
