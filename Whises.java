package com.codegnan.ControlStatements;
import java.util.Scanner;
public class Whises {

	public static void main(String[] args) {
		Scanner ob=new Scanner(System.in);
		System.out.println("Enter City Nmae : ");
		String city=ob.next();
		if(city.equalsIgnoreCase("Hyderabad")) {
			System.out.println("Hello Hyderabadi.... Welcome");
		}
		else {
			if(city.equalsIgnoreCase("AndhraPradesh")){
				System.out.println("Hello Andhra..... Welcome");
			}
			else {
				if(city.equalsIgnoreCase("Chennai")){
					System.out.println("Hello Madrasi..... Vanakkam");
				}
				else {
					if(city.equalsIgnoreCase("banglore")){
						System.out.println("Hello Kannadiga..... Namaskara");
					}
					else {
						System.out.println("Enter Valid City");
					}
				}
			}
		}
		ob.close();

	}

}
