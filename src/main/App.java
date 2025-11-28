package main;

import java.util.Scanner;
import java.util.TreeMap;


import bean.Camera_bean;
import menu.App_Menu;
import validation.Login_validation;

public class App {
	   
	public static void main(String[] args) {
		
		       Scanner sc = new Scanner(System.in);
			
			   double wallet_money = 1000.00;
			   TreeMap<Integer, Camera_bean> map =new TreeMap<>();
			   map.put(11,new Camera_bean(11,"Something","Some",200.00,"AVAILABLE"));
			   map.put(12,new Camera_bean(12,"Some","Another",100.00,"AVAILABLE"));
			   map.put(13,new Camera_bean(13,"NIKON","DSLR-D700",500.00,"AVAILABLE"));
			   map.put(14,new Camera_bean(14,"Samsung","SM123",200.00,"AVAILABLE"));
			   map.put(15,new Camera_bean(15,"SONY","SONY1234",123.00,"AVAILABLE"));
			   map.put(16,new Camera_bean(16,"Sony","DSLR12",200.00,"AVAILABLE"));
			   map.put(17,new Camera_bean(17,"cannon","5030",25000.00,"AVAILABLE"));
			   map.put(18,new Camera_bean(18,"nikon","2030",500.00,"AVAILABLE"));
			   map.put(19,new Camera_bean(19,"Khadeer","ONEPLUS",50000.00,"AVAILABLE"));

			
			System.out.println("+--------------------------------------+");
			System.out.println("|      WELCOME TO CAMERA RENTAL APP    |");
			System.out.println("+--------------------------------------+");
			
			System.out.print("Enter the Username - ");
			String uname=sc.next();
			
			System.out.print("Enter the Password - ");
			String pwd=sc.next();
			
			if(Login_validation.validate(uname,pwd))
			{
				App_Menu.menu(map,wallet_money);
			}
			
			else
			{
				System.out.println("OOPS!.You are not a Authenticated User.");
			}

	} // main end 
	
}// class end


