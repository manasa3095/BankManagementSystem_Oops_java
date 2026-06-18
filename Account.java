package com.mits.model;

public abstract class Account {
	private int id;
	private String nme;
	private Cust c;
	private double bal;
	
	public Account(int id, String nme, Cust c, double b) {
		super();
		this.id = id;
		this.nme = nme;
		this.c = c;
		this.bal = b;
	}
	
	public void deposit(double b) {
		if(b<0) {
			System.out.println("Enter Correct Amount");
			return;
		}
		this.bal+=b;
		System.out.println("Amount Rs: "+b+" credited into your account Successfully ");
	}
	public abstract void withdraw(double b);

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNme() {
		return nme;
	}

	public void setNme(String nme) {
		this.nme = nme;
	}

	public Cust getC() {
		return c;
	}

	public void setC(Cust c) {
		this.c = c;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	@Override
	public String toString() {
		return "ACCOUNT DETAILS: \n"+"Acc id=" + id + "\nBank name=" + nme + "\nBalance=" + bal +"\nCUSTOMER DETAILS: \n"+c;
	}
}
