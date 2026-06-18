package com.mits.model;

public class Current extends Account{
	final int overdraft=-5000;
	public Current(Cust c,int id2,String n2,double b){
		super(id2,n2,c,b);
	}
    public void withdraw(double b) {
    	double v=getBal()-b;
		if(v>=overdraft) {
			super.setBal(v);
			System.out.println("Amount "+b+" is debitted from your account");
		}
		else
			System.out.println("Cannot withraw "+b+" Amount"+"\nInsufficient Balance");
		}
}
	