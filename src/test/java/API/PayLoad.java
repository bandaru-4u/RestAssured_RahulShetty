package API;

public class PayLoad {

	public static String ComplexPayLoad()
	{
		String payLoad =  "{\r\n"
				+ "	\"dashboard\": {\r\n"
				+ "		\"purchaseAmount\": 910,\r\n"
				+ "		\"website\": \"rahulshettyacademy.com\"\r\n"
				+ "		},\r\n"
				+ "		\"courses\": [\r\n"
				+ "		{\r\n"
				+ "		\"title\": \"Selenium\",\r\n"
				+ "		\"price\": 50,\r\n"
				+ "		\"copies\": 5\r\n"
				+ "		},\r\n"
				+ "		{\r\n"
				+ "		\"title\": \"Playwright\",\r\n"
				+ "		\"price\": 40,\r\n"
				+ "		\"copies\": 4\r\n"
				+ "		},\r\n"
				+ "		{\r\n"
				+ "		\"title\": \"RPA\",\r\n"
				+ "		\"price\": 30,\r\n"
				+ "		\"copies\": 3\r\n"
				+ "		}\r\n"
				+ "		]\r\n"
				+ "	}	";
		
		return payLoad;
		
	}
	
	
	public static String addBook()
	{
		String payLoad = "{\r\n"
				+ "\r\n"
				+ "\"name\":\"Learn Appium Automation with Java\",\r\n"
				+ "\"isbn\":\"bcd\",\r\n"
				+ "\"aisle\":\"227\",\r\n"
				+ "\"author\":\"John foe\"\r\n"
				+ "}\r\n"
				+ "";
		return payLoad;
	}
}
