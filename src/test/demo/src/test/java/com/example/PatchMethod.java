package com.example;
import static io.restassured.RestAssured.given;
 

public class PatchMethod
 {
public static void main(String[] args)
{
System.out.println("Test is started ");
String str=given().pathParam("id",2).header("Content-Type", "application/json").
body("{ \r\n" + //
        "            \"id\": 2,\r\n" + //
        "            \"name\": \"tempt.js Essentials\",\r\n" + //
        "            \"price\": 400\r\n" + //
        "        }").
when().patch("http://localhost:3000/books/{id}").
then().statusCode(200).extract().asString();
System.out.println("response is"+str);




}







}
