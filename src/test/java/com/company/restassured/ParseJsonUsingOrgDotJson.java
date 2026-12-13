package com.company.restassured;

import org.json.JSONArray;
import org.json.JSONObject;

public class ParseJsonUsingOrgDotJson {

    public static void main(String[] args) {
        

        String jsonString = """
        {
              "name": "Alice",
              "age": 28,
              "skills": ["Java", "Spring", "SQL"]
            }       
        """;


         JSONObject jsonObject = new JSONObject(jsonString);

         System.out.println(jsonObject.get("name"));
         System.out.println(jsonObject.get("age"));

         JSONArray jsonArray = jsonObject.getJSONArray("skills");

         for(int i=0 ; i <jsonArray.length() ;i++) 
         System.out.println(jsonArray.get(i));
    }
    
}


//Code Reference : https://www.google.com/search?q=json+parser+code+in+java&rlz=1C5AJCO_enIN1205IN1205&biw=1512&bih=861&sca_esv=e81d6517f99d42ba&sxsrf=AKL5yDizoa4vZ2wj_L-Llw2aJJfQev1NwA%3A1797058522694&ei=2u8ca5PuKfWL4-EP8euk2AY&oq=JsonParsor&gs_lp=Egxnd3Mtd2l6LXNlcnAiCkpzb25QYXJzb3IqBwgAGLECGCcyBxAjGLECGCcyERAAGIAEGIoFGJECGLEDGIMBMhEQABiABBiKBRiRAhixAxiDATILEAAYgAQYigUYkQIyCRAAGIAEGAoYCzIJEAAYgAQYChgLMgkQABiABBgKGAsyCRAAGIAEGAoYCzIJEAAYgAQYChgLMgkQABiABBgKGAtIgBhQAFj3BHABeAGQAQCYAXigAXiqAQMwLjG4AQHIAQD4AQH4AQKYAgKgAoIBqAIQwgIHECMY6gIYJ8ICFxAAGIAEGIoFGJECGOcGGOoCGLQC2AEBwgIaEAAYgAQYigUYkQIY5wYYtAcY6gIYtALYAQGYAwbxBTeB8BY5giQDugYGCAEQARgBkgcDMS4xoAfaB7IHAzAuMbgHfMIHBTAuMS4xyAcGgAgB&sclient=gws-wiz-serp
