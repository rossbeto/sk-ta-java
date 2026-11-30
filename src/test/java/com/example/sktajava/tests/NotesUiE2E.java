package com.example.sktajava.tests;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

import com.example.sktajava.api.NotesApiClient;
import com.example.sktajava.config.TargetProfile;
import com.example.sktajava.pages.NotesPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import java.util.UUID;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

/** The notes page, the same scenarios as ta-playwright-py. */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class NotesUiE2E {

  final TargetProfile profile = TargetProfile.current();
  Playwright playwright;
  Browser browser;

  @BeforeAll
  void start() {
    playwright = Playwright.create();
    browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(profile.headless()));
  }

  @AfterAll
  void stop() {
    playwright.close();
  }

  Page page() {
    return browser.newContext().newPage();
  }

  @Test
  @Tag("prod-safe")
  void thePageShowsTheNotesList() {
    new NotesPage(page()).open(profile.targetUrl());
  }

  @Test
  void addANote() {
    Assumptions.assumeFalse(profile.prodSafeOnly(), "prod runs read-only tests only");
    String title = "ta-java-" + UUID.randomUUID();
    var notes = new NotesPage(page()).open(profile.targetUrl()).add(title);
    assertThat(notes.note(title)).isVisible();
  }

  @Test
  void archiveHidesANote() {
    Assumptions.assumeFalse(profile.prodSafeOnly(), "prod runs read-only tests only");
    String title = "ta-java-" + UUID.randomUUID();
    new NotesApiClient(profile.apiUrl()).create(title);
    var notes = new NotesPage(page()).open(profile.targetUrl()).archive(title);
    assertThat(notes.note(title)).hasCount(0);
  }
}
