package Orders_RestAssured_RSheety;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.io.File;

import POJO3.LoginRequest;
import POJO3.LoginResponse;

public class Ecommerce_APITEST {

	public static void main(String arg[]) {
		
		

		RequestSpecification reqspec = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();

		LoginRequest l = new LoginRequest();
		l.setUserEmail("shubhamlokare@gmail.com");
		l.setUserPassword("Shubham@123");
		
		//Login

		RequestSpecification reqlogin = given().spec(reqspec).body(l);
		LoginResponse lr = reqlogin.when().post("/api/ecom/auth/login").then().log().all().extract().response()
				.as(LoginResponse.class);
		
	String token=lr.getToken();
	String userid=lr.getUserId();
		
		//Add Product
		
	RequestSpecification reqSAddProduct=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
			.addHeader("authorization",token)
			.build();
	RequestSpecification reqAddProduct=given().log().all().spec(reqSAddProduct).param("productName","Laptop").param("productAddedBy", userid)
	.param("productCategory","fashion").param("productSubCategory","shirts").param("productPrice","11500")
	 .param("productDescription", "Addias Originals")
     .param("productFor", "women").multiPart("productImage",new File("C:\\Automation_Practice\\playwright_java_OCT\\s1.png"));
	
	String addProductResponse=reqAddProduct.when().post("/api/ecom/product/add-product")
	.then().extract().response().asString();
	
	System.out.println(addProductResponse);
	
	JsonPath js=new JsonPath(addProductResponse);
	String pid=js.get("productId");
	System.out.println(pid);
	
	//create order
	
RequestSpecification reqSCreateOrder=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
                                                               .addHeader("authorization",token)
                                                               .setContentType(ContentType.JSON)
                                                               .build();


	


reqSCreateOrder.given().spec(reqSCreateOrder).body(null);
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
}
