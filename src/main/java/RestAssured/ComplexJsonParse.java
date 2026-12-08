package RestAssured;

import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JsonPath js=new JsonPath("{\r\n"
				+ "  \"dashboard\": {\r\n"
				+ "    \"purchaseAmount\": 910,\r\n"
				+ "    \"website\": \"rahulshettyacademy.com\"\r\n"
				+ "  },\r\n"
				+ "  \"courses\": [\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"Selenium Python\",\r\n"
				+ "      \"price\": 50,\r\n"
				+ "      \"copies\": 6\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"Cypress\",\r\n"
				+ "      \"price\": 40,\r\n"
				+ "      \"copies\": 4\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"RPA\",\r\n"
				+ "      \"price\": 45,\r\n"
				+ "      \"copies\": 10\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}");
		
		int csize=js.getInt("courses.size()");
		System.out.println(csize);
		int pamoint=js.getInt("dashboard.purchaseAmount");
		System.out.println(pamoint);
		String title=js.getString("courses[1].title");
		System.out.println(title);
		
		for(int i=0;i<csize;i++) {
			String Alltitle=js.getString("courses["+i+"].title");
			System.out.println(Alltitle);
					
		}
		
		for(int i=0;i<csize;i++) {
			String Alltitle=js.getString("courses["+i+"].title");
			if(Alltitle.equalsIgnoreCase("RPA")) {
				int price=js.getInt("courses["+i+"].price");
				System.out.println(price);
				break;
			}
			
		}
		int sum=0;
		for(int i=0;i<csize;i++) {
			 sum=sum+js.getInt("courses["+i+"].price") * js.getInt("courses["+i+"].copies");
		}
		System.out.println("sum is="+sum);
	}

}
