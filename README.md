# 6PM storefront tests with Selenium

[![CI](https://github.com/sammostafijurr/selenium_webTesting_6PM_java/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/sammostafijurr/selenium_webTesting_6PM_java/actions/workflows/ci.yml)

GitHub Actions runs `mvn -Dtest=SearchFormTest test` on pushes and pull requests. The test uses the existing SearchPage in headless Chrome to submit a query containing spaces and an ampersand. It uses a local HTML form, so it does not check the live store or sign in to any account.

I used the 6PM storefront to practise organising a Java browser suite. The [TestNG suite](testngg.xml) lists the scenarios. Each test calls page objects so that a change to a button or menu can be handled in one place.

## What the scripts do

- Enter a product search, submit it and return to the home page.
- Open categories, clearance pages, brands, gift cards and promotions.
- Follow footer links for shipping, returns, FAQs and customer support.
- Walk through registration, account sign-in and the Amazon sign-in and sign-out screens.

## How to read a run

Most scripts exercise browser actions. A run can finish without proving the result was correct. For example, submitting a search shows that the form accepted the input. To verify the search itself, I’d also compare the displayed query and product list with the expected results.

## Project layout

| Directory | Responsibility |
| --- | --- |
| [Tests](src/main/java/Tests) | TestNG scenarios grouped by feature |
| [Module](src/main/java/Module) | Page objects and reusable actions |
| [Model](src/main/java/Model) | Locators, browser helpers and waits |
| [Base](src/main/java/Base) | Chrome setup and teardown |

## Local setup

Open the Maven project in a Java IDE with JDK 11 and Chrome installed. The project uses Selenium WebDriver, WebDriverManager, TestNG and Allure TestNG. Select `testngg.xml` as the TestNG suite.

### Account tests

These tests read credentials from the environment and skip the scenario if either value is missing. Leave the variables unset for a run without account actions.

| Scenario | Email variable | Password variable |
| --- | --- | --- |
| My Account | `SIXPM_ACCOUNT_EMAIL` | `SIXPM_ACCOUNT_PASSWORD` |
| Registration | `SIXPM_REGISTER_EMAIL` | `SIXPM_REGISTER_PASSWORD` |
| Amazon sign-in | `SIXPM_AMAZON_EMAIL` | `SIXPM_AMAZON_PASSWORD` |

Use dedicated test accounts only in an approved environment. Registration can create a real account. Set the variables privately in your local run configuration or CI secret store. Keep saved browser sessions, reports and build output out of version control.
