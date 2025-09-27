package com.playingwithobjects;

public class Fruit {

		String type = "Orange";
		
		public static void main(String[] args) {
			Fruit f1 = new Fruit();
			System.out.println(f1.type);
			Fruit.test(f1);
			f1.test1(f1);
		}
		public static void test(Fruit f2)
		{
			System.out.println(f2.type);
		}
		public void test1(Fruit f3)
		{
			System.out.println(type);
			System.out.println(f3.type);
		}
}
