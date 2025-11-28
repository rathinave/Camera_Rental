package operations;

import java.util.Scanner;
import java.util.TreeMap;

import bean.Camera_bean;

public class Rent_a_camera {
	
	public static double function(TreeMap<Integer, Camera_bean> map, double wallet_money)
	{
		     Scanner sc = new Scanner(System.in);
		     System.out.println("=============================================================================================");
			 System.out.println("|| FOLLOWING IS THE LIST OF CAMERA(S)                                                      ||");
			 System.out.println("=============================================================================================");
			 View_all_camera.function(map);
			 
			 System.out.print("ENTER THE CAMERA ID YOU WANT TO RENT: ");
			 int camera_id = sc.nextInt();

			 System.out.println("====================================================================================================");
			 
			 if(map.containsKey(camera_id)) {
				 
				 Camera_bean cb = map.get(camera_id);
				 
				 if(cb.getPrice() <= wallet_money && cb.getStatus().equals("AVAILABLE"))
				 {
					 cb.setStatus("RENTED");
			         System.out.println("✅ YOUR TRANSACTION FOR CAMERA "
			                 + cb.getBrand() + " " + cb.getModel()
			                 + " WITH RENT INR. " + cb.getPrice()
			                 + " HAS SUCCESSFULLY COMPLETED.");
			         System.out.println("====================================================================================================");
			         wallet_money -= cb.getPrice();
				 }
				 
				 else {
					 System.out.println("=============================================================================================");
			         System.out.println("❌ ERROR: TRANSACTION FAILED DUE TO INSUFFICIENT WALLET BALANCE / THE CAMERA ALREADY RENTED ❌");
			         System.out.println("PLEASE DEPOSIT THE AMOUNT IN YOUR WALLET / CHOSSE ANOTHE AVILABLE CAMERA");
			         System.out.println("=============================================================================================");
				 }
			 }
			 
			 else {
				 System.out.println("YOUR CAMERA ID IS NOT IN THE LIST");
			 }

	        return wallet_money;
		
	} // method end

}
