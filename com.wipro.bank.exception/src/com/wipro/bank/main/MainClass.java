package com.wipro.bank.main;
import java.util.Scanner;
import com.wipro.bank.service.BankService;
public class MainClass {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankService bs=new BankService();
		bs.calculate(1000,5,58,"Male");
		bs.calculate(700,10,68,"Female");
		bs.calculate(800,5,58,"Female");
		bs.calculate(600,10,60,"Male");
		bs.calculate(1100,5,22,"Male");
		
	}
}
