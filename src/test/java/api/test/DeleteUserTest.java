package api.test;

import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;

public class DeleteUserTest {
	
	
	@Test()
	void deleteUser()
	{
		UserEndpoints.deleteUser("jorge.wisoky").then().log().all();
	}

}
