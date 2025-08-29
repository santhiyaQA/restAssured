package restAssured;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class extrademo {
  @Test
  public void f() {
	  
	  RestAssured.given().header("Content-Type","application/json")
	     .when().get("https://reqres.in/api/users?page=2").then().statusCode(200).log().all();

	  Response res = (Response) RestAssured.given().when().get("https://reqres.in/api/users?page=2");
	  Object total = res.then().extract().path("total");
	  System.out.println("total res is"+total);
	  String avatar = res.then().extract().path("data[1].avatar");
	  System.out.println("Avatar value is"+avatar);
	  String email = res.then().extract().path("data[4].email");
	  System.out.println("Email id is "+email);
  }
  

 

  @Test

    public void body_Assertion() {

  	 RestAssured.rootPath = "data[0]";

  	 RestAssured.given().log().all().queryParam("page", 2).when().get("https://reqres.in/api/users")

  	            .then()

  	            .body("id",equalTo(7))

  	            .body("email",equalTo("michael.lawson@reqres.in"))

  	            .body("avatar",equalTo("https://reqres.in/img/faces/7-image.jpg"));

    }

  }

