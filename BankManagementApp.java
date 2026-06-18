package com.mits.view;
import java.util.*; 
import com.mits.controller.*;
public class BankManagementApp {
	private static Scanner n;

	public static void main(String[] args) {
		BankService bs=new BankService();
		do {
			System.out.println("==================================================");
			System.out.println("1.Create Customer \n2.Create Account\n3.Withdraw\n4.Deposit\n5.checkBalance\n6.PrintDetails\n7.Exit");
			n = new Scanner(System.in);
			int ch=n.nextInt();
			switch(ch) {
			case 1->{
				System.out.println("Enter Cust Id: ");
				int i=n.nextInt();
				System.out.println("Enter Cust Name : ");
				n.nextLine();
				String nme=n.nextLine();
				bs.createCust(i,nme);
			}
			case 2->{
				System.out.println("Enter Acc Id");
				int i=n.nextInt();
				System.out.println("Enter Acc Name");
				n.nextLine();
				String n2=n.nextLine();
				System.out.println("Enter Balance");
				double d=n.nextDouble();
				System.out.println("Enter Cust ID");
				int cust=n.nextInt();
				System.out.println("Choose Account Type");
				System.out.println("1.Savings Account \n2.Current Account\n");
			    int at=n.nextInt();
			     bs.createAccount(i,n2,d,cust,at);
			    }
			case 3->{
				System.out.println("Enter Account Id");
				int ai=n.nextInt();
				System.out.println("Enter Amount ");
				double b=n.nextDouble();
				bs.withdraw(ai,b);	
			}
			case 4->{
				System.out.println("Enter Account Id");
				int ai=n.nextInt();
				System.out.println("Enter Amount ");
				double b=n.nextDouble();
				bs.deposit(ai,b);
				
			}
			case 5->{
				System.out.println("Enter Account Id");
				int ai=n.nextInt();
				bs.checkBal(ai);
			}
			case 6->{
				System.out.println("Enter Account Id");
				int ai=n.nextInt();
				bs.details(ai);
			}
		    case 7->{
		    	 System.out.println("==================================================");
			   return;

			}
				
			}
			System.out.println("==================================================");
		}while(true);
	}
}
