package restAssured;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class Demo2 {
	@Test(priority = 1,enabled = true)
	  public void Header_demo() {
			  RestAssured.given().header("Content-Type","application/json")
			  .when().get("https://reqres.in/api/users?page=2").then().statusCode(200).log().all();
	  }
	@Test(priority = 2,enabled = true)
	public void Query_param() {
		 RestAssured.given().header("Content-Type","application/json").queryParam("page", 2)
		  .when().get("https://reqres.in/api/users").then().log().all().statusCode(200);
	}
	@Test(priority = 3,enabled = true)
	public void Query_param_Petstore() {
		 RestAssured.given().header("Content-Type","application/json").queryParam("status","sold")
		 .when().get("https://petstore.swagger.io/v2/pet/findByStatus").then().log().all().statusCode(200);
	}
	@Test(priority = 2,enabled = false)
	public void Query_param_HashMap() {
		Map<String,Object> QP= new HashMap<String,Object>();
		QP.put("page", 2);
		QP.put("role", "user");
		RestAssured.given().when().queryParams(QP).when().get("https://reqres.in/api/users").then().log().all().statusCode(200);
	}
//	 
//	@Test
//	public void Path_param() {
//		RestAssured.given().pathParam("petId", 5813).when().get("https://petstore.swagger.io/v2/pet/{petId}").then().log().all().statusCode(200);
//	}
	}