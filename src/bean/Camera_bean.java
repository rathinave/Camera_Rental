package bean;

public class Camera_bean {
	
	public  int Camera_ID;
	public  String Brand;
	public  String Model;
	public  double Price;
	public  String Status;
	public Camera_bean() {
		super();
	}
	public Camera_bean(int camera_ID, String brand, String model, double price, String status) {
		super();
		Camera_ID = camera_ID;
		Brand = brand;
		Model = model;
		Price = price;
		Status = status;
	}
	public int getCamera_ID() {
		return Camera_ID;
	}
	public void setCamera_ID(int camera_ID) {
		Camera_ID = camera_ID;
	}
	public String getBrand() {
		return Brand;
	}
	public void setBrand(String brand) {
		Brand = brand;
	}
	public String getModel() {
		return Model;
	}
	public void setModel(String model) {
		Model = model;
	}
	public double getPrice() {
		return Price;
	}
	public void setPrice(double price) {
		Price = price;
	}
	public String getStatus() {
		return Status;
	}
	public void setStatus(String status) {
		Status = status;
	}
	
	

}
