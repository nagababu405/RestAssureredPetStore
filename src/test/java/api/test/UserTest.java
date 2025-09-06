package api.test;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {
	
	
	Faker faker ;
	User userPayload;
	public Logger logger;
	
	
	@BeforeClass
	public void setup()
	{
		faker = new Faker();
		userPayload = new User() ;
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	
		//logs
		logger = LogManager.getLogger(this.getClass());
		
	}
	
	@Test(priority = 1)
	void testPostUser() throws InterruptedException
	{
		logger.info("Creating user");
		Response response = UserEndpoints.createUser(userPayload);
		response.then().log().all();
	
		Assert.assertEquals(response.getStatusCode(), 200);
		
		
		
	}
	
	@Test(priority = 2 , dependsOnMethods = "testPostUser")
	void testgetUserByName()
	{
		
		System.out.println("test --"+this.userPayload.getUsername());
		
		Response response = UserEndpoints.readUser(this.userPayload.getUsername());
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);

		
	}
	
	
	@Test(priority = 3 , dependsOnMethods = "testgetUserByName")
	void testupdateUser() throws InterruptedException
	{
		//Updating using same pay-load (Which will re genrate )
		
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		
		System.out.println(this.userPayload.getUsername());
		
		Response response = UserEndpoints.updateUser(this.userPayload.getUsername(), userPayload);
		
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		//Thread.sleep(50000);
		
		//Checking data after update
        Response responseAfterUpdate = UserEndpoints.readUser(this.userPayload.getUsername());
        
        responseAfterUpdate.then().log().all();
        
		Assert.assertEquals(responseAfterUpdate.getStatusCode(), 200);
		
		
	}
	
	@Test(priority = 4 , dependsOnMethods = "testupdateUser")
	void testDeleteUserByName()
	{
	    Response response = UserEndpoints.deleteUser(this.userPayload.getUsername());
	    Assert.assertEquals(response.getStatusCode(), 200);
	}

}
