package restAssured;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.google.gson.Gson;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Demo4 {
	@Test(dataProvider = "generateTestData")
	  public void f(String name_data, String job_data) {
		  Map<String,Object> Bodyparams = new HashMap<String, Object>();
		  Bodyparams.put("name", name_data);
		  Bodyparams.put("job", job_data);
		  String payload = new Gson().toJson(Bodyparams);
		  RestAssured.given().header("Content-Type","application/json")
		                     .contentType(ContentType.JSON).body(payload)
		                     .when().post("https://reqres.in/api/users").then().log().body().statusCode(201);
	  }
	  @DataProvider
	  public Object[][] generateTestData() {
	    Object[][] data = {
	    					{ "aravind", "trainer" },
	    					{ "Kevin", "Developer" },
	    					{"Steve","Tester"}
	    };
	    return data;
	  }
	}
