package operations;

import java.util.Scanner;
import java.util.TreeMap;

import bean.Camera_bean;
import menu.App_Menu;

public class My_camera {
	
	  public static void  functions(TreeMap<Integer, Camera_bean> map,double wallet_money)
	  {
		          Scanner sc = new Scanner(System.in);
		    	 
		         System.out.println("=======================================================================================");
				 System.out.println("||------------------------> THIS IS MY CAMERA LIBRARY <------------------------------||");
				 System.out.println("=======================================================================================");
				 while(true) {
				  
						System.out.println("+----------------------------------------+");
						System.out.println("|           CAMERA LIBRARY MENU          |");
						System.out.println("+----------------------------------------+");
						System.out.println("| 1. ADD THE CAMERA                      |");
						System.out.println("| 2. REMOVE THE CAMERA                   |");
						System.out.println("| 3. VIEW ALL MY CAMERAS                 |");
						System.out.println("| 4. GO TO THE PREVIOUS MENU             |");
						System.out.println("+----------------------------------------+");
						System.out.print("ENTER YOUR OPTION: ");

				         int option = sc.nextInt();
				     
				         if(option == 1) {
				    	  
				        	 while(true) {
				             System.out.print("ENTER THE CAMERA ID: ");
				             int id = sc.nextInt();
				         if(!map.containsKey(id)) {
				        	 
					         System.out.print("ENTER THE CAMERA BRAND: ");
					         String brand = sc.next();
					         System.out.print("ENTER THE CAMERA MODEL: ");
					         String model = sc.next();
					         System.out.print("ENTER THE CAMERA PRICE(PER DAY): ");
					         double price = sc.nextFloat();
				             String status = "AVAILABLE";
				         if(price > 0) {
				        	 map.put(id, new Camera_bean(id, brand, model, price, status));
				        	 System.out.println("=======================================================================================");
					         System.out.println("|| YOUR CAMERA HAS BEEN SUCCESSFULLY ADDED TO THE MENU                               ||");
					         System.out.println("=======================================================================================");
					         break;
				         }
				         else {
				        	 System.out.println("=======================================================================================");
					         System.out.println("|| PLEASE! ADD VALID AMOUNT TO ADD A CAMERA                                          ||");
					         System.out.println("=======================================================================================");
				         }
				         
				        
				         }
				         else {
				        	 System.out.println("=======================================================================================");
					         System.out.println("|| CAMERA ID IS ALREADY EXITS IN THE LIST PLEASE ENTER VALID DATAS                                            ||");
					         System.out.println("=======================================================================================");
				         }
				         
				         } // inside if while
				         }
				         else if(option == 2) {
				        	 
				             System.out.print("ENTER THE CAMERA ID TO REMOVE: ");
				             int id = sc.nextInt();
				             
				             if(map.containsKey(id)) {
				            	 map.remove(id);
				            	 System.out.println("=======================================================================================");
				                 System.out.println("|| CAMERA SUCCESSFULLY REMOVED FROM THE MENU                                         ||");
				                 System.out.println("=======================================================================================");
				             }
				             else {
				            	 
				            	 System.out.println("=======================================================================================");
				                 System.out.println("|| THE CAMERA ID IS NOT IN THE MENU!                                                 ||");
				                 System.out.println("=======================================================================================");
				             } 
				           }
				         
				         else if(option == 3) {
				        	 View_all_camera.function(map);
				         }
				         
				         else {
				        	 
				        	    System.out.println("======================================================================");
				                System.out.println("||---------------->> GOING TO THE APP MENU PAGE <<------------------||");
				                System.out.println("======================================================================");
				        	    break;
				         }
				         
                   } // while end
 
	  } // method end

}
