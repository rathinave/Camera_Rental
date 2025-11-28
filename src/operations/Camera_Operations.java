package operations;

import java.util.TreeMap;

import bean.Camera_bean;

public class Camera_Operations {
	
	public static void  camera(TreeMap<Integer, Camera_bean> map, double wallet_money)
	{
		
		My_camera.functions(map,wallet_money);
	}
	
	public static double rent(TreeMap<Integer, Camera_bean> map, double wallet_money)
	{
		return Rent_a_camera.function(map,wallet_money);
	}
	
	public static double wallet(double wallet_money)
	{
		
		return My_wallet.function(wallet_money);
	}
	
	public static void view(TreeMap<Integer, Camera_bean> map, double wallet_money)
	{
		View_all_camera.function(map);
	}

}
