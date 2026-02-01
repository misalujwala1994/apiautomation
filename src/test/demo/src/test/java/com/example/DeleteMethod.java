package com.example;
import static io.restassured.RestAssured.given;
 

public class DeleteMethod 

{
     public static void main(String[] args) 
  
  {
    System.out.println("Test is started ");
    String str=given().pathParam("id",2).header("Content-Type", "application/json").
    
when().delete("http://localhost:3000/books/{id}").
then().statusCode(200).extract().asString();
System.out.println("response is"+str);


  }

}



