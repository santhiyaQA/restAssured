package restAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;

public class Demo1_rs {
	
		  @Test(priority = 1)
		  public void style01() {
			    RequestSpecification rs= RestAssured.given();
				Response  Res= rs.get("https://reqres.in/api/users/2");
				Res.prettyPrint();
			    ValidatableResponse VR = Res.then();
			    VR.statusCode(200);
		  }
//		  @Test(priority = 2,enabled = false)
//		  public void style02() {
//			  RestAssured.given().when().get("https://reqres.in/api/users?page=2").then().statusCode(200).log().body();
//
//		  }
//		  @Test
//		  public void Coffee_demo() {
//			  String key="cba4fdcb-727d-f725-c412-1264254b72d1";
//			  RestAssured.given().when().get("https://webservice.toscacloud.com/api/training/Coffees/"+key).then().statusCode(200).log().all();
//		  }
		}

