# sk-ta-java: a Java test-automation project. `make help` lists the targets.
.DEFAULT_GOAL := help
.PHONY: help setup fmt lint test browsers e2e report ci

JAVA_HOME := $(shell scripts/find-jdk.sh 25)
export JAVA_HOME
BUILD := ./mvnw -B -ntp
PROFILE ?= local

help: ## List targets
	@grep -E '^[a-z-]+:.*## ' $(MAKEFILE_LIST) | awk -F':.*## ' '{printf "  %-10s %s\n", $$1, $$2}'

setup: ## Resolve dependencies
	$(BUILD) -q validate

fmt: ## Format (Spotless)
	$(BUILD) -q spotless:apply

lint: ## Spotless + Checkstyle
	$(BUILD) -q spotless:check checkstyle:check

test: ## The framework's own tests + compile every scenario (no browser, no target)
	$(BUILD) verify -DskipITs

browsers: ## Install Playwright's Chromium (once)
	$(BUILD) -q exec:java -Dexec.classpathScope=test -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"

e2e: ## The scenarios against PROFILE's target (default local: start py-fastapi first); prod runs prod-safe only
	$(BUILD) verify -Dprofile=$(PROFILE) -DskipTests=false -Dsurefire.skip=true $(if $(filter prod,$(PROFILE)),-Dgroups=prod-safe,)

report: ## Allure report from target/allure-results (needs the allure CLI)
	allure generate target/allure-results -o target/allure-report --clean

ci: setup lint test ## What the PR pipeline runs (no target needed)
