package com.playingwithobjects;

public class Employee {

		int a = 10;
		public static void main(String[] args) {
			Employee e1 =  returnObj();
			System.out.println(e1);
			System.out.println(e1.a);
			Employee e2 = Employee.returnObj();
			System.out.println(e2);
			System.out.println(e2.a);
		}
		
		public static Employee returnObj()
		{
			return new Employee();
		}
}