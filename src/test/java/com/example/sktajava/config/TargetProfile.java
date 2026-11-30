package com.example.sktajava.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

/**
 * The target profile from {@code profiles/<profile>.properties} (system property {@code profile}, default local).
 *
 * @param name profile name
 * @param targetUrl the app under test
 * @param headless browser mode
 * @param prodSafeOnly only read-only tests (prod)
 */
public record TargetProfile(String name, String targetUrl, boolean headless, boolean prodSafeOnly) {

  public static TargetProfile current() {
    return load(System.getProperty("profile", "local"));
  }

  public static TargetProfile load(String name) {
    Properties p = new Properties();
    try (InputStream in = TargetProfile.class.getResourceAsStream("/profiles/" + name + ".properties")) {
      if (in == null) {
        throw new IllegalArgumentException("unknown profile " + name);
      }
      p.load(in);
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
    var profile = new TargetProfile(
        name, p.getProperty("target.url"), Boolean.parseBoolean(p.getProperty("browser.headless", "true")),
        Boolean.parseBoolean(p.getProperty("prod.safe.only", "false")));
    if (!name.equals("local") && !profile.targetUrl().startsWith("https://")) {
      throw new IllegalStateException("deployed targets must be https: " + profile.targetUrl());
    }
    return profile;
  }

  public String apiUrl() {
    return targetUrl.replaceAll("/$", "") + "/api/v1";
  }
}
