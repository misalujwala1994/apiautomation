package com.example;

 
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
//JsonPath jsonPath = new JsonPath(str);
// int firstid =jsonPath.getInt("data[0].id");
// System.out.println(firstid);
// int Secid =jsonPath.getInt("data[1].id");
// System.out.println(Secid);
// String firstbook =jsonPath.getString("data[0].name");
// System.out.println(firstbook);

}
}
 
