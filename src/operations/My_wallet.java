package operations;

import java.util.Scanner;

public class My_wallet {
	
	public static double function(double wallet_money) {
		 Scanner sc = new Scanner(System.in);
			 
		     System.out.println("=====================================================================================");
			 System.out.println("-------------------------------->>WALLET DETAILS<<-----------------------------------");
			 System.out.println("=====================================================================================");
			 System.out.println("YOUR CURRENT WALLET BALANCE IS -> INR : " + wallet_money);
			 System.out.print("DO YOU WANT TO DEPOSIT MORE AMOUNT TO YOUR WALLET? \n1. YES\n2. NO\nEnter your choice: ");
			 String choice = sc.next();
			 System.out.println("=====================================================================================");
			 
			 if(choice.equals("yes")) {
				 
				 System.out.println("=====================================================================================");
				 System.out.print("ENTER THE AMOUNT TO DEPOSIT -> INR : ");
				 double deposite_money = sc.nextDouble();
				 wallet_money = wallet_money + deposite_money;
				 System.out.println("=====================================================================================");
			     System.out.println("✅ WALLET UPDATED SUCCESSFULLY!");
			     System.out.println("YOUR CURRENT WALLET BALANCE -> INR : " + wallet_money);
			     System.out.println("=====================================================================================");
			 }
			 else {
				 System.out.println("=====================================================================================");
			     System.out.println("❌ WALLET BALANCE NOT UPDATED");
			     System.out.println("YOUR CURRENT WALLET BALANCE -> INR : " + wallet_money);
			     System.out.println("=====================================================================================");
			 }
		 
	     return wallet_money;
	}


}
