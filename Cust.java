package com.mits.model;

public class Cust {
	private int id;
	private String nme;
	public Cust(int id, String nme) {
		super();
		this.id = id;
		this.nme = nme;
	}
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
	@Override
	public String toString() {
		return "Cust id= " + id + "\nCust Name=" + nme;
	}	
}
