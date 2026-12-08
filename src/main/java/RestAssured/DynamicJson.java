package RestAssured;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class DynamicJson {
	
	@Test
	public void addBook() {
		RestAssured.baseURI="http://216.10.245.166";
		String response=given().header("Content-Type","application/json")
		.body("{\r\n"
				+ "  \"name\": \"Learn Appium Automation with Java\",\r\n"
				+ "  \"isbn\": \"bczd\",\r\n"
				+ "  \"aisle\": \"2270\",\r\n"
				+ "  \"author\": \"John foe\"\r\n"
				+ "}")
		.when().post("Library/Addbook.php")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
	
		JsonPath js=new JsonPath(response);
		String id=js.getString("ID");
	}

}
