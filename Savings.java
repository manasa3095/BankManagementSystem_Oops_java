package com.mits.model;

public class Savings extends Account{
	final double minBal=1000;
	public Savings(Cust c,int id2,String n2,double b){
		super(id2,n2,c,b);
		
	}
	public void withdraw(double b) {
		double v=getBal()-b;
		if(v>=minBal) {
			super.setBal(v);
			System.out.println("Amount "+b+" is debitted from your account");
			return;
		}
			System.out.println("Cannot withraw "+b+" Amount"+"\nInsufficient Balance");
		}
	}
