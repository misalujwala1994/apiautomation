package com.example;

public class Payload 
{
    public static String body(String name,int prize ) 
    {
      return "{\r\n" + //
                        "\"id\": 1,\r\n" + //
                        "\"name\": \""+ name +"\",\r\n" + //
                        "\"price\": "+ prize +"\r\n" + //
                        "}";
    }
}
