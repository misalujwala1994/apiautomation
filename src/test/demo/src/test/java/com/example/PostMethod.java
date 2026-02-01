package com.example;

import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class PostMethod 

{
  public static void main(String[] args) 
  
  {
    System.out.println("Test is started ");
    String str=given().header("Content-Type", "application/json").
    body(Payload.body("ujwala", 0)).


    // body(" {\r\n" + //
    //         "            \"id\": 1,\r\n" + //
    //         "            \"name\": \"ecllips\",\r\n" + //
    //         "            \"price\": 371\r\n" + //
    //         " }").
when().post("http://localhost:3000/books").
then().statusCode(201).extract().asString();
System.out.println("response is"+str);

   
    


}
  }
