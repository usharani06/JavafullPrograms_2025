import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.*;

import  static io.restassured.RestAssured.*;


import files.API_payload;
public class basic_pgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//given - all inputs
		// when - resource, method
		//then - validation status
	// Add place API
		RestAssured.baseURI="https://rahulshettyacademy.com";
		String s= given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json")
		.body(API_payload.addplace())
		.when().post("/maps/api/place/add/json")	
		.then().assertThat().statusCode(200).body("scope",equalTo("APP"))
		.header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
		
		System.out.println(s);
		JsonPath js=new JsonPath(s);
		 String placeid =js.get("place_id");
		 System.out.println("Place id value :" +placeid);
		 
		 // update new place
		 
		 String newplace="10 SBK college walk, APK";
		 
		 given().log().all().queryParam("Key", "qaclick123").header("Content-Type","application/json").body("{\r\n"
		 		+ "\"place_id\":\""+placeid+"\",\r\n"
		 		+ "\"address\":\""+newplace+"\",\r\n"
		 		+ "\"key\":\"qaclick123\"\r\n"
		 		+ "}")
		 .when().put("/maps/api/place/update/json")
		 .then().log().all().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));
		 
		 		 
		 //using get check new place is updated
		 
		String saved_address=  given().log().all().queryParam("key","qaclick123")
		 .queryParam("place_id",placeid)
		 .when().get("/maps/api/place/get/json")
		 .then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		JsonPath js1=new JsonPath(saved_address);
		String actual_address= js1.get("address");
		System.out.println(actual_address);
	
		
		 
	}
	

	

	// Add place --->  update place  with new address ---> validate new address is available in response 

}
