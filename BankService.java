package com.mits.controller;
import java.util.*;
import com.mits.model.*;
public class BankService {
	HashMap<Integer,Cust> c=new HashMap<>();
	HashMap<Integer,Account> c2=new HashMap<>();
	public void createCust(int i,String n) {
		Cust cust=new Cust(i,n);
		c.put(i,cust);
		System.out.println("Customer Created Successfully");
	}
	public void createAccount(int id,String n2,double am,int ci,int at) {
		if(c.containsKey(ci)) {
		if(at==1) {
			Account a=new Savings(c.get(ci),id,n2,am);
			c2.put(id, a);
		}
		if(at==2) {
			Account a=new Current(c.get(ci),id,n2,am);
			c2.put(id, a);
		}
		System.out.println((at==1?"Savings":"Current")+" Account created Successfully");
		}
		else {
			System.out.println("Invalid Cust Id");
		}
	}
	public void deposit(int ai,double b) {
		if(c2.containsKey(ai)) {
			c2.get(ai).deposit(b);
		}
		else {
			System.out.println("Account Not Found !!!!!");
		}
	}
	public void withdraw(int ai,double b) {
		if(c2.containsKey(ai)) {
			c2.get(ai).withdraw(b);
		}
		else {
			System.out.println("Account Not Found !!!!!");
		}
	}
    public void checkBal(int ai) {
    	  if(c2.containsKey(ai)) {
    		  System.out.println("Account Id : "+ai+"\nBALANCE : "+c2.get(ai).getBal());
    	  }
    	  else {
    		  System.out.println("Account Not Found !!!!!");
    	  }
    }
    public void details(int ai) {
    	if(c2.containsKey(ai)) {
  		  System.out.println(c2.get(ai));
  	  }
  	  else {
  		  System.out.println("Account Not Found !!!!!");
  	  }
    }
	
}
