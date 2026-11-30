package com.example.sktajava.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/** The notes page: locators by data-testid live here only. */
public final class NotesPage {

  private final Page page;

  public NotesPage(Page page) {
    this.page = page;
  }

  public NotesPage open(String baseUrl) {
    page.navigate(baseUrl + "/");
    page.getByTestId("notes").waitFor();
    return this;
  }

  public NotesPage add(String title) {
    page.getByTestId("title").fill(title);
    page.getByTestId("add").click();
    return this;
  }

  public Locator note(String title) {
    return page.getByTestId("note").filter(new Locator.FilterOptions().setHasText(title));
  }

  public NotesPage archive(String title) {
    note(title).getByTestId("archive").click();
    return this;
  }
}
