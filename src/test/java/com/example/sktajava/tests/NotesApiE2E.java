package com.example.sktajava.tests;

import static org.hamcrest.Matchers.equalTo;

import com.example.sktajava.api.NotesApiClient;
import com.example.sktajava.config.TargetProfile;
import java.util.UUID;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/** The JSON API with REST Assured. */
class NotesApiE2E {

  final TargetProfile profile = TargetProfile.current();
  final NotesApiClient api = new NotesApiClient(profile.apiUrl());

  @Test
  @Tag("prod-safe")
  void listAndUnknown() {
    api.get("/notes").then().statusCode(200);
    api.get("/notes/" + UUID.randomUUID()).then().statusCode(404).contentType("application/problem+json");
  }

  @Test
  void createAndArchive() {
    Assumptions.assumeFalse(profile.prodSafeOnly(), "prod runs read-only tests only");
    String id = api.create("ta-java-" + UUID.randomUUID());
    api.archive(id);
    api.get("/notes/" + id).then().body("archived", equalTo(true));
  }
}
