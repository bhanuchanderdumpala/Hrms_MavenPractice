package hrms.testscripts;
import hrms.pages.Baseclass;
import org.testng.annotations.Test;
import hrms.pages.Login;

public class TC001_Login extends Baseclass {
	
	@Test
	public void testLogin()  {
		System.out.println("Executing Login Test Case");
		openapplication();
		
		Login.loginuser("sureshit", "sureshit");
		closeapplication();
		
	}

}
