package com.javaintro;

public class Student {
	String name;
		@Override
		protected void finalize() throws Throwable {
			System.out.println("object destroy");
		}
		void g1() {
			Student s3 = new Student();
			s3.name = "gayatri";
			System.out.println(s3.name);
		}
	 void main() {
		
		 Student s1 = new Student();
		 Student s2 = new Student();
		 Student s4 = new Student();
		 s1.name = "Madhu";
		 s2.name = "Gayathri";
		 System.out.println(s1);
		 System.out.println(s1.hashCode());
		 


		 int a = 0x2b2fa4f7;
		 System.out.println(a);
		//Nullifying the object
			s1 = null;
			s2 = null;
		//Re-Assigning the object
			s1 = s2;
			
		//Anonymous 
	     System.out.println(new Student().name);
	//Scope---
	     s4.g1();
	
		 System.gc();
		 
	}

}


