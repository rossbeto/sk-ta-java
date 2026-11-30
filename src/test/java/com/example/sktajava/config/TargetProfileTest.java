package com.example.sktajava.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.api.Test;

/** The framework itself (no browser, no target): `make test`. */
class TargetProfileTest {

  @ParameterizedTest
  @ValueSource(strings = {"local", "ci", "stg", "prod"})
  void everyProfileLoads(String name) {
    var profile = TargetProfile.load(name);
    assertThat(profile.apiUrl()).endsWith("/api/v1");
    assertThat(profile.prodSafeOnly()).isEqualTo(name.equals("prod"));
  }

  @Test
  void unknownProfiles() {
    assertThatThrownBy(() -> TargetProfile.load("qa")).isInstanceOf(IllegalArgumentException.class);
  }
}
