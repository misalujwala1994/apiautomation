
 
import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import io.restassured.path.json.JsonPath;
//io.restassured.response.Response;
 
public class GetMethod
{
public static void main(String args[])
{
System.out.println("Test is started ");
RestAssured.baseURI="http://localhost:3000"; //http://localhost:3000/books
String str = given().header("Content-Type","application/json")
.when().get("/books")  //endpoint
.then().statusCode(200).extract().asString();
System.out.println("Response is "+str);
JsonPath jsonPath = new JsonPath(str);
System.out.println(jsonPath.prettyPrint());
System.out.println(jsonPath.getString("data[0].name"));
System.out.println(jsonPath.getString("data[0].price"));
System.out.println(jsonPath.getString("data[2].name"));
System.out.println(jsonPath.getString("data[1].price"));
}
}
 