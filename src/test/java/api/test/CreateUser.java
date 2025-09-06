package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

public class CreateUser {
	
	
	Faker faker ;
	User userPayload;
	
	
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
	
		
	}
	
	@Test(priority = 1)
	void testcreateUser() throws InterruptedException
	{
		Response response = UserEndpoints.createUser(userPayload);
		response.then().log().all();
	
		Assert.assertEquals(response.getStatusCode(), 200);
		
		System.out.println(this.userPayload.getUsername());
		
		//Thread.sleep(50000);
		
	}

}
