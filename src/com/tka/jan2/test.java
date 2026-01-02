package com.tka.jan2;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Productpojo P1= new  Productpojo(1,"Mobile",25000,"Electronics");
		 Productpojo P2= new  Productpojo(2,"laptop",85000,"Electronics");
		 Productpojo P3= new  Productpojo(3,"Tablet",50000,"Electronics");
		 Productpojo P4= new  Productpojo(4,"Speaker",30000,"Electronics");
		 System.out.println(P1);
		 System.out.println(P2);
		 System.out.println(P3);
		 System.out.println(P4);
		 P2.setP_name("macbook");
		 System.out.println(P2);
	}

}
