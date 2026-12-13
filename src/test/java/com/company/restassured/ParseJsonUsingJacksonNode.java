package com.company.restassured;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ParseJsonUsingJacksonNode{

    public static void main(String[] args) throws Exception{
        

        String jsonString = """
        {
            "User":
            {
            "name": "Alice",
            "age": 28,
            "skills": ["Java", "Spring", "SQL"]
            }    
            }      
        """;


         ObjectMapper mapper = new ObjectMapper();

         JsonNode rootNode = mapper.readTree(jsonString);
         System.out.println(rootNode.path("User").path("name").asText());
         System.out.println(rootNode.path("User").path("age").asText());
         
         
         JsonNode jsonnode = rootNode.path("User").path("skills");
        
         
         for (JsonNode skills : jsonnode) {
             System.out.println(skills.asText());
         }


         for (int i = 0; i < jsonnode.size(); i++) {
             System.out.println(jsonnode.get(i).asText());
         }
         
    
}
    
}


//Reference Code : https://www.google.com/search?q=Json+Parser+code+in+java&sca_esv=e81d6517f99d42ba&rlz=1C5AJCO_enIN1205IN1205&biw=1512&bih=861&sxsrf=AKL5yDiKm-obYlWOeuKzkYG72gDZcf2hXg%3A1797057165582&ei=jeoca_f-IrGQ4-EPnNO0qAo&uact=5&oq=Json+Parser+code+in+java&gs_lp=Egxnd3Mtd2l6LXNlcnAiGEpzb24gUGFyc2VyIGNvZGUgaW4gamF2YTIGEAAYFhgeMgYQABgWGB4yBhAAGBYYHjIFEAAY7wVIlWlQAFiuYnABeAGQAQCYAf8BoAHKFqoBBjguMTUuMbgBA8gBAPgBAZgCGaACtheoAhTCAgcQIxjqAhgnwgIWEAAYgAQYigUYQxjnBhjqAhi0AtgBAcICHBAuGIAEGIoFGEMY5wYYxwEY0QMY6gIYtALYAQHCAgQQIxgnwgIKEAAYgAQYigUYQ8ICEBAAGIAEGIoFGEMYsQMYgwHCAgsQABiABBiKBRiRAsICEBAAGIAEGBQYhwIYsQMYgwHCAg0QABiABBiKBRhDGLEDwgINEAAYgAQYFBiHAhixA8ICCxAAGIAEGLEDGIMBwgIFEAAYgATCAhEQABiABBiKBRiRAhixAxiDAcICCBAAGIAEGLQHwgIKEAAYgAQYFBiHAsICCBAAGBYYHhgKwgILEAAYgAQYigUYhgOYAwbxBYEc_Ibr98lcugYGCAEQARgBkgcGOS4xNS4xoAfce7IHBjguMTUuMbgHsBfCBwYxLjIwLjTIBzyACAE&sclient=gws-wiz-serp
