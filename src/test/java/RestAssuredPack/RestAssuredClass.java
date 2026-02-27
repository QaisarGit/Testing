package RestAssuredPack;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class RestAssuredClass {
	
	@Test
	public void RestAssuredGet() {
		
		Response response=RestAssured.get("https://reqres.in/api/users?page=2");
		
		System.out.println("time ===="+response.time()); 
		System.out.println("get time  "+response.getTime());
		System.out.println("status code "+response.getStatusCode());
		System.out.println("status line   "+response.getStatusLine());
		System.out.println("get body as string  "+response.getBody().asString());
		System.out.println("content type  \n\n  "+response.getHeader("content-type"));
		System.out.println("\n\n pretty print \n\n"+response.prettyPrint());
		
		int stcode =response.getStatusCode();
		 
		Assert.assertEquals(stcode, 200); 
		
		
		
	}
	

}
