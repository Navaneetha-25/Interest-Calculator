package com.wipro.bank.main;
import java.util.Scanner;
import com.wipro.bank.service.BankService;
public class MainClass {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter tenure:");
		int tenure=sc.nextInt();
		System.out.println("Enter principal:");
		float principal=sc.nextFloat();
		System.out.println("Enter age:");
		int age=sc.nextInt();
		System.out.println("Enter gender:");
		String gender=sc.next();
		BankService bs=new BankService();
		bs.calculate(principal, tenure, age, gender);
	}
}
