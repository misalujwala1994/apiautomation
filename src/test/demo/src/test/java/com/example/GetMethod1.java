package com.example;
import static io.restassured.RestAssured.given;
import io.restassured.RestAssured;

public class GetMethod1 
{
    public static void main(String args[])
   {String str=given().pathParam("id",1).header("Content-Type", "application/json").

when().get("http://localhost:3000/books/{id}").
then().statusCode(200).extract().asString();
System.out.println("response is"+str);






}
}
