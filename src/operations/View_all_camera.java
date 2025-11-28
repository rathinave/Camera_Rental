package operations;

import java.util.Map;
import java.util.TreeMap;

import bean.Camera_bean;

public class View_all_camera {
	
	public static void function(TreeMap<Integer, Camera_bean> map) {
		
		 System.out.println("=======================================================================================");
	     System.out.printf("| %-10s | %-15s | %-15s | %-20s | %-10s|\n",
	             "CAMERA_ID", "CAMERA_BRAND", "CAMERA_MODEL", "CAMERA_PRICE(PER DAY)", "STATUS");
	     System.out.println("=======================================================================================");

	     for(Map.Entry<Integer, Camera_bean> en : map.entrySet()) {
	         Camera_bean cameraDetails = en.getValue();
	         System.out.printf("| %-10d | %-15s | %-15s | %-20.2f | %-10s |\n",
	                 cameraDetails.getCamera_ID(),
	                 cameraDetails.getBrand(),
	                 cameraDetails.getModel(),
	                 cameraDetails.getPrice(),
	                 cameraDetails.getStatus());
	     }

	     System.out.println("=======================================================================================");
	}


}
