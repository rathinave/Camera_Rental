package menu;

import java.util.Scanner;
import java.util.TreeMap;

import bean.Camera_bean;
import operations.Camera_Operations;

public class App_Menu {
	
	public static void menu(TreeMap<Integer, Camera_bean> map, double wallet_money)
	{
		   Scanner sc = new Scanner(System.in);
			
			boolean flag = true;
			while(flag)
			{
				
			    System.out.println("+----------------------------------------+");
			    System.out.println("|              CAMERA APP MENU           |");
			    System.out.println("+----------------------------------------+");
			    System.out.println("| 1. MY CAMERA                           |");
			    System.out.println("| 2. RENT A CAMERA                       |");
			    System.out.println("| 3. VIEW ALL CAMERAS                    |");
			    System.out.println("| 4. MY WALLET                           |");
			    System.out.println("| 5. EXIT                                |");
			    System.out.println("+----------------------------------------+");

			    System.out.print("ENTER THE OPTIONS TO PROCEED NEXT:");
			    int option = sc.nextInt();
			    
			    switch (option) {
				case 1: {
					
					   Camera_Operations.camera(map,wallet_money);
					   break;
				}
				case 2: {
					  wallet_money =  Camera_Operations.rent(map,wallet_money);
			          break;
				}
				case 3: {
					   Camera_Operations.view(map,wallet_money);
					   break;
				}
				case 4: {
					  wallet_money =  Camera_Operations.wallet(wallet_money);
					  break;
				}
				default:
			        System.out.println("-------------------------------------------------");
			        System.out.println("✅ EXITED FROM THE APPLICATION. THANK YOU!");
			        System.out.println("-------------------------------------------------");
			        flag = false;
				} // switch end 
			    	
			} // while end 
		
	} //  method end

}
