# 6PM E-commerce UI Test Automation

A Java and Selenium WebDriver project that automates browser interactions for the 6PM storefront. I used TestNG to organize the scenarios and a Page Object Model (POM) structure to keep page actions separate from test code.

## What I automated

- **Product search:** Enter a search term, submit it, and return to the homepage.
- **Account workflows:** Exercise the account registration form, My Account sign-in, and the Amazon sign-in and sign-out flow.
- **Storefront navigation:** Open product categories, clearance, brands, gift cards, and homepage promotions.
- **Footer navigation:** Exercise customer service, shipping, returns, FAQs, site map, coupons, and social media links.

## Tech stack

Java 11 · Selenium WebDriver · TestNG · Maven · WebDriverManager · Chrome · Allure TestNG

## Project structure

- `src/main/java/Base/`: Shared Chrome setup and teardown.
- `src/main/java/Model/`: Centralized locators, browser helpers, and wait utilities.
- `src/main/java/Module/`: Page objects and reusable browser actions.
- `src/main/java/Tests/`: TestNG scenarios grouped by feature.
- `testngg.xml`: TestNG suite configuration.

## Running the suite

Import the project into a Maven-compatible Java IDE, select JDK 11, and install Chrome. The suite entry point is `testngg.xml`, which can be opened as a TestNG run configuration. Before running account flows, move credentials out of the source and use authorized test accounts in an approved test environment.

## Current scope

The scenarios primarily exercise UI interactions and navigation. They do not consistently assert expected outcomes, so a completed run should not be read as proof that registration or sign-in succeeded.
