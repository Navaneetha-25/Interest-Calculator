package com.wipro.bank.service;
import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;
public class BankService {
        public boolean validateData(float principal,int tenure,int age,String gender) {
        	try {
        		if(principal <500) {
        			System.out.println("Principal should be more than 500");
        			throw new BankValidationException();
        		}
        		if(tenure!=5 && tenure!=10) {
        			System.out.println("The tenure should be either 5 or 10");
        		throw new BankValidationException();
        	}
        	if(!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
            System.out.println("The gender should be male or female");
            new BankValidationException();
            }
            if(age<1 || age>100) {
            	System.out.println("The age should be between 1 to 100");
            	throw new BankValidationException();
            }
            }catch (BankValidationException e) {
            	System.out.println(e);	
           return false; }
        	return true;        } 
   public void calculate(float principal,int tenure,int age,String gender) {
	   if (validateData(principal,tenure,age,gender)) {
		   RDAccount acc = new RDAccount(tenure,principal);
		   acc.setInterest(age, gender);
		   float interest=acc.calculateInterest();
	       System.out.println("Total Interest: "+interest);
	       float amountDeposited=acc.calculateAmountDeposited();
	       System.out.println("Amount deposited: "+amountDeposited);
	       float maturityAmount=acc.calculateMaturityAmount(amountDeposited,interest);
	       System.out.println("Maturity Amount: "+maturityAmount);
   }else {
	   System.out.println("Calculation aborted!");
   }}}
