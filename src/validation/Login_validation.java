package validation;

public class Login_validation {
	
	public static boolean validate(String name,String password)
	{
		boolean flag = false;
		if(name.equals("admin") && password.equals("admin123"))
		{
			return true;
		}
		return flag;
	}

}
