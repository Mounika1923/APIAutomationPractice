package files;

public class LibraryApiRequestBody {
	
	
	public static String PostApiPayLoad(String bookName, String isbn ,int aisle, String author)
	{
		return "{\r\n"
				+ "  \"name\": \""+bookName+"\",\r\n"
				+ "  \"isbn\": \""+isbn+"\",\r\n"
				+ "  \"aisle\": \""+aisle+"\",\r\n"
				+ "  \"author\": \""+author+"\"\r\n"
				+ "}";
	}

	public static String deleteApiPayLoad(String id)
	{
		return "{\r\n"
				+ "\"ID\" : \""+id+"\"\r\n"
				+ "} ";
	}
}
