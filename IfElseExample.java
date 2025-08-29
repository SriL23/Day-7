package com.codegnan.ControlStatements;
import java.util.Scanner;
public class IfElseExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ob=new Scanner(System.in);
		double accountbalance=50000.0;
		System.out.println("enter withdraw amount");
		double withdraw=ob.nextDouble();
		if(withdraw<=accountbalance&&withdraw%100==0) {
			accountbalance-=withdraw;
			System.out.println("withdraw ammount "+withdraw+" successfully..... available balance "+accountbalance);
		}
		else {
			System.out.println("Insufficient Balance");
		}
		ob.close();

	}

}
