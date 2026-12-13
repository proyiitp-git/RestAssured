package com.company.restassured;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CrudUsers {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://reqres.in/api";
    }

    @Test
    public void getUsers() {

        Response response = RestAssured
                .given()
                .header("x-api-key", "reqres-free-v1")
                .contentType(ContentType.JSON)
                .when()
                .get("/users/2");

        System.out.println(response.getBody().prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 200, "Status Code Mismatch");

        Assert.assertEquals(response.jsonPath().getInt("data.id"), 2);
        Assert.assertEquals(response.jsonPath().getString("data.email"), "janet.weaver@reqres.in");
    }

    @Test
    public void getAllusers() {

        Response response = RestAssured
                .given()
                .queryParam("page", 2)
                .contentType(ContentType.JSON)
                .when()
                .get("/users/");

        Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Response:" + response.prettyPrint());

        String namelist = response.jsonPath().getString("data.first_name");
        System.out.println("Data:" + namelist);

        List<String> names = response.jsonPath().getList("data.first_name");
        Assert.assertEquals(names.get(0), "Michael");

        JSONArray jsonarray = new JSONArray(response.jsonPath().getList("data"));
        Object obj = jsonarray.get(0);
        JSONObject jsonObject = (JSONObject) obj;
        System.out.println("bcd" + jsonObject.getInt("id"));
        Assert.assertEquals(7, jsonObject.getInt("id"));

        Assert.assertEquals(response.jsonPath().getString("data.first_name[0]"), "Michael");

    }

    @Test
    public void createUser() {

        String body = """
        {
          "name": "Pramod",
          "job": "Software"
        }    
        """;

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/users");

        System.out.println("Response:" + response.prettyPrint());
        Assert.assertEquals(response.getStatusCode(), 201, "User not created");
        Assert.assertEquals(response.jsonPath().getString("name"), "morpheus");
        Assert.assertEquals(response.jsonPath().getString("job"), "leader");
        Assert.assertNotNull(response.jsonPath().getString("id"), "id is null");
        Assert.assertNotNull(response.jsonPath().getString("createdAt"), "createdAt is null");

    }

    @Test
    public void updateUser_put() {

        String body = """

        {
          "name": "morpheus",
          "job": "zion resident"
        }

        """;

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/users");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("job"), "zion resident");
        Assert.assertNotNull(response.jsonPath().getString("updatedAt"));

    }

    @Test
    public void updatePartially_Patch() {

        String body = """

        {
                  "job": "apna job"
        }

        """;

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .patch("/users");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("job"), "apna job");
        Assert.assertNotNull(response.jsonPath().getString("updatedAt"));

    }

    @Test
    public void deleteUser() {

        Response response = RestAssured
                .when()
                .delete("/users/2");

        Assert.assertEquals(response.getStatusCode(), 204, "Delete failed");
        Assert.assertTrue(response.getBody().asString().isEmpty(), "Expected empty body");

    }

    //Negative Tests
    @Test
    public void getUser_notFound() {
        Response response = RestAssured.get("/users/23");
        Assert.assertEquals(response.getStatusCode(), 404);
    }

    // 1. No Auth — API Key in Header
    @Test
    public void apiKeyHeaderAuth() {
        Response response = RestAssured
                .given()
                .header("x-api-key", "reqres-free-v1") // API key sent as header
                .when()
                .get("/users/2");

        int id = response.path("data.id");
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(id, 2);
    }

    //2. API Key as Query Parameter
    @Test
    public void apiKeyQueryParamAuth() {
        Response response = RestAssured
                .given()
                .queryParam("api_key", "reqres-free-v1") // API key in URL
                .when()
                .get("/users/2");

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    //3. Basic Authentication
    //a) Preemptive (sends credentials without waiting for 401 challenge)
    @Test
    public void basicPreemptiveAuth() {
        Response response = RestAssured
                .given()
                .auth()
                .preemptive()
                .basic("user", "password") // username, password
                .when()
                .get("/users/2");

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    //b) Challenged (waits for server's 401 challenge, then resends with credentials)
    @Test
    public void basicChallengedAuth() {
        Response response = RestAssured
                .given()
                .auth()
                .basic("user", "password")
                .when()
                .get("/users/2");

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    //c) Manual — Base64 encoded Authorization header
    @Test
    public void basicManualAuth() {
        String credentials = "user:password";
        String encoded = java.util.Base64.getEncoder()
                .encodeToString(credentials.getBytes());

        Response response = RestAssured
                .given()
                .header("Authorization", "Basic " + encoded)
                .when()
                .get("/users/2");

        Assert.assertEquals(response.getStatusCode(), 200);
    }

    //4. Bearer Token (OAuth2 / JWT)
    @Test
    public void bearerTokenAuth() {
        String token = "your-jwt-token-here";

        // Approach 1: built-in oauth2()
        Response response = RestAssured
                .given()
                .auth()
                .oauth2(token)
                .when()
                .get("/users/2");

        Assert.assertEquals(response.getStatusCode(), 200);

        // Approach 2: manual header
        Response response2 = RestAssured
                .given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/users/2");

        Assert.assertEquals(response2.getStatusCode(), 200);
    }

    //5. OAuth 2.0 — Client Credentials Flow (token from auth server)
    @Test
    public void oauth2ClientCredentials() {
        // Step 1: fetch access token
        Response tokenResponse = RestAssured
                .given()
                .contentType(ContentType.URLENC)
                .formParam("grant_type", "client_credentials")
                .formParam("client_id", "your-client-id")
                .formParam("client_secret", "your-client-secret")
                .when()
                .post("https://auth-server.com/oauth/token");

        String accessToken = tokenResponse.path("access_token");
        Assert.assertNotNull(accessToken);

        // Step 2: use token to access protected resource
        Response response = RestAssured
                .given()
                .header("Authorization", "Bearer " + accessToken)
                .when()
                .get("https://api.example.com/users/2");

        Assert.assertEquals(response.getStatusCode(), 200);
    }

}
