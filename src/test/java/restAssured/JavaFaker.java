package restAssured;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.google.gson.Gson;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class JavaFaker {
  @Test
  public void java_faker() {
	  Faker fake = new Faker();
	  System.out.println(fake.name().firstName());
	  System.out.println(fake.name().fullName());
	  System.out.println(fake.phoneNumber().cellPhone());
	  System.out.println(fake.address().zipCode());
	  System.out.println(fake.name().username());
  }
  @Test
  public void Rest_faker() {
	  Faker fake1= new Faker();
	  String Myname = fake1.name().fullName();
	  String MyJob = fake1.job().position();

	  //Request with payload Gson Object -POST Method
	  Map<String,Object> Bodyparams = new HashMap<String, Object>();
	  Bodyparams.put("name", Myname);
	  Bodyparams.put("job", MyJob);
	  String payload = new Gson().toJson(Bodyparams);
	  RestAssured.given().header("Content-Type","application/json").contentType(ContentType.JSON).body(payload)
	                     .when().post("https://reqres.in/api/users").then().log().all().statusCode(201);
  }
}

