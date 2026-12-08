package RestAssured;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class BugTest {
	
	public static void main(String arg[]) {
		RestAssured.baseURI="https://shubhamlokare1999.atlassian.net";
		String response=given().header("Content-Type","application/json")
		.header("Authorization","Basic c2h1YmhhbWxva2FyZTE5OTlAZ21haWwuY29tOkFUQVRUM3hGZkdGMEw4ZDZCemVhTUFCdTFmN240ZS1oVUNOZ1drUWtia3l0ZThyUVRucGlSSmhKZHQzeGttR2dva2FYM3NRQ3Nfam1NMEEtRnlka09HSE1HVmdZU3RJZGlNVEI2TFlkcFpKeVV5VXV4ZWtnLXl3R1gzOWZEejEybWVDUFI2RDNMSERjaVVMTTJleFhQSFd3TS1YeFBQRnFmNERRMmpKaUJvUGtxOUJOS1FXbUVaYz01OEE2QjkzOA==")
		.body("{\r\n"
				+ "    \"fields\": {\r\n"
				+ "        \"project\": {\r\n"
				+ "            \"key\": \"SLPROJ\"\r\n"
				+ "        },\r\n"
				+ "        \"summary\": \"Dropdown not working in Tab\",\r\n"
				+ "        \"description\": \"Creating of an issue using project keys and issue type names using the REST API\",\r\n"
				+ "        \"issuetype\": {\r\n"
				+ "            \"name\": \"Bug\"\r\n"
				+ "        }\r\n"
				+ "    }\r\n"
				+ "}")
		.when().post("//rest/api/2/issue")
		.then().log().all().assertThat().statusCode(201).extract().response().asString();
	
		JsonPath js=new JsonPath(response);
		String id=js.get("id");
		System.out.println("ID is="+id);
		
		given().header("X-Atlassian-Token","no-check").pathParam("key",id)
		.header("Authorization","Basic c2h1YmhhbWxva2FyZTE5OTlAZ21haWwuY29tOkFUQVRUM3hGZkdGMEw4ZDZCemVhTUFCdTFmN240ZS1oVUNOZ1drUWtia3l0ZThyUVRucGlSSmhKZHQzeGttR2dva2FYM3NRQ3Nfam1NMEEtRnlka09HSE1HVmdZU3RJZGlNVEI2TFlkcFpKeVV5VXV4ZWtnLXl3R1gzOWZEejEybWVDUFI2RDNMSERjaVVMTTJleFhQSFd3TS1YeFBQRnFmNERRMmpKaUJvUGtxOUJOS1FXbUVaYz01OEE2QjkzOA==")
		.multiPart("file",new File("C:\\Users\\shubham_lokare\\OneDrive - Persistent Systems Limited\\Pictures\\Screenshots")).log().all()
		
		.when().post("//rest/api/3/issue/{key}/attachments")
		.then().log().all().assertThat().statusCode(200);
	}

}
