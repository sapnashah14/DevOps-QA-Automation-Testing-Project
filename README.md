# QA Automation Project

## About the Project

This is my web automation testing project, created as part of my software testing training.

I have used Selenium WebDriver with Java to automate test cases on the Automation Exercise website. I have also used TestNG and Cucumber to organize and execute test cases.

The main aim of this project is to practice automating real website scenarios and understand how an automation framework works.

## Tools and Technologies

- Java
- Selenium WebDriver
- TestNG
- Cucumber
- Maven
- Page Object Model (POM)
- Extent Reports
- Apache POI (Excel)

## What I Have Worked On

- Searching for products and checking product details.
- Submitting the Contact Us form.
- Adding products to the cart.
- Updating product quantity and removing products.
- Testing guest checkout.
- Testing user registration and order placement.

## Project Structure

- `src/main/java` – Base class and utility classes.
- `src/test/java` – Test classes, page classes, step definitions, hooks and runners.
- `TestData` – Test data files.
- `testdata` – Excel test data.
- `screenshots` – Screenshots captured during testing.

## How to Run

Clone the repository:

```bash
git clone https://github.com/sapnashah14/QA-Automation-Project.git
```

Go to the project folder:

```bash
cd QA-Automation-Project
```

Run smoke tests:

```bash
mvn clean test -Psmoke
```

Run regression tests:

```bash
mvn clean test -Pregression
```

## Author

Sapna Shah
