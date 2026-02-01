package com.example;
import static io.restassured.RestAssured.given;
 

public class PutMethod 
{
public static void main(String args[])
{
System.out.println("Test is started ");
String str=given().pathParam("id",4)
.header("Content-Type","application/json")
.body("{\r\n" + //
        "            \r\n" + //
        "            \"id\": 4,\r\n" + //
        "            \"name\": \"API Testing with rest\",\r\n" + //
        "            \"price\": 592\r\n" + //
        "        }").
               

when().get("http://localhost:3000/books/{id}").
then().statusCode(200).extract().asString();
System.out.println("response is"+str);





}


}
