package com.example.sktajava.api;

import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.Map;

/** REST Assured client for {@code /api/v1/notes}: test data setup and the API checks. */
public final class NotesApiClient {

  private final String baseUrl;

  public NotesApiClient(String baseUrl) {
    this.baseUrl = baseUrl;
  }

  public String create(String title) {
    return given().baseUri(baseUrl).contentType(ContentType.JSON).body(Map.of("title", title))
        .post("/notes").then().statusCode(201).extract().path("id");
  }

  public Response get(String path) {
    return given().baseUri(baseUrl).get(path);
  }

  public void archive(String id) {
    given().baseUri(baseUrl).post("/notes/" + id + "/archive").then().statusCode(200);
  }
}
