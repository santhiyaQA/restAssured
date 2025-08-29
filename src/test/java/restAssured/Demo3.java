package restAssured;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.google.gson.Gson;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Demo3 {
  @Test
  public void function1() {
	  
	  Map<String,Object> m = new HashMap<String,Object>();
	  m.put("name", "Santhiya");
	  m.put("job", "SE");
	  
	  String value= new Gson().toJson(m);
	  
	  RestAssured.given().header("Content-Type","application/json").contentType(ContentType.JSON).body(value)
	  .when().post("https://reqres.in/api/users").then().log().all().statusCode(201);
  }
  
public void function2() {
	  
	  Map<String,Object> m = new HashMap<String,Object>();
	  m.put("name", "Santhiya");
	  m.put("job", "engineer");
	  
	  String value= new Gson().toJson(m);
	  
	  RestAssured.given().header("Content-Type","application/json").contentType(ContentType.JSON).body(value)
	  .when().post("https://reqres.in/api/users/2").then().statusCode(201).log().body();
  }




//@Test
//
//  public void rest_delete() {
//
//	  String baseURI = "https://reqres.in";
//
//	  RestAssured.given().when().delete(baseURI+ "/api/users/2")
//
//	  .then().statusCode(204).log().body();
//
//  }

  public void Rest_PUT() {

	  Map<String,Object> Bodyparams = new HashMap<String, Object>();

	  Bodyparams.put("name", "aravind");

	  Bodyparams.put("job", "Developer");

	  System.out.println(Bodyparams);

	  String payload = new Gson().toJson(Bodyparams);

	  RestAssured.given().header("Content-Type","application/json")

	                     .contentType(ContentType.JSON).body(payload).when().put("https://reqres.in/api/users/2")

	                     .then().statusCode(200).log().body();

  }
}
