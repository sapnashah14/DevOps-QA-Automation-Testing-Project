# DevOps QA Automation and Performance Testing Project

## 1. About the Project

This project was created as part of my software testing and DevOps training.

I have used Selenium WebDriver with Java to automate test cases on the Automation Exercise website. I have also used Apache JMeter to perform API functional testing and performance testing on the DummyJSON API.

The project also includes Jenkins Freestyle and Pipeline jobs to execute tests and manage test results.

## 2. Tools and Technologies

- Java 21
- Selenium WebDriver
- TestNG
- Cucumber
- Maven
- Page Object Model (POM)
- Extent Reports
- Apache POI
- Apache JMeter 5.6.3
- BlazeMeter
- Jenkins
- Git and GitHub
- Windows 11

## 3. Applications Under Test

**Web Application:** Automation Exercise  
https://www.automationexercise.com/

**API Application:** DummyJSON REST API  
https://dummyjson.com/

## 4. Project Modules

### A. Selenium Automation Testing

I have automated the following scenarios:

- Searching for products and checking product details.
- Submitting the Contact Us form.
- Adding products to the shopping cart.
- Updating product quantity and removing products.
- Testing guest checkout.
- Testing user registration and order placement.

The framework uses Java, Selenium WebDriver, TestNG, Cucumber, Maven and Page Object Model.

### B. JMeter API Testing

I have used Apache JMeter to perform functional and performance testing on the DummyJSON API.

**Functional Testing**
- GET and POST API requests.
- Request and response validation.
- Assertions and test data configuration.

**Performance Testing**
- Baseline testing.
- Load testing.
- Spike testing.
- Endurance testing.

I have also generated JTL result files and HTML dashboard reports.

### C. BlazeMeter

I used BlazeMeter to record API requests and saved the recorded test script as a JMeter JMX file.

### D. Jenkins Integration

I have created Jenkins Freestyle and Pipeline jobs for test execution.

The jobs include build execution, test result handling and artifact archiving.

## 5. Project Structure

```text
DevOps-QA-Automation-Testing-Project/
│
├── src/
├── data/
├── TestData/
├── screenshots/
├── JMeter/
│   ├── Functional_get_post.jmx
│   ├── 01_Baseline_Test.jmx
│   ├── 02_load_test.jmx
│   ├── 03_Spike_Test.jmx
│   ├── 04_endurance_test.jmx
│   └── Blazemeter_Recording/
│
├── jenkins/
├── documentation/
│   ├── JMETER TEST PLAN.docx
│   └── PERFORMANCE_TESTING_TEST_SCENARIOS_And_CASES.xlsx
│
├── evidence/
│   └── screenshots/
│       ├── freestyle/
│       └── pipeline/
│
├── pom.xml
├── regression.xml
├── smoke.xml
└── README.md
```

## 6. How to Clone the Repository

Clone the repository:

```bash
git clone https://github.com/sapnashah14/DevOps-QA-Automation-Testing-Project.git
```

Navigate to the project folder:

```bash
cd DevOps-QA-Automation-Testing-Project
```

## 7. Selenium Automation - CLI Execution

Make sure Java and Maven are installed and configured.

**Run Smoke Tests:**

```bash
mvn clean test -Psmoke
```

**Run Regression Tests:**

```bash
mvn clean test -Pregression
```

Test execution results are generated in the Maven Surefire reports.

## 8. JMeter - CLI Execution

Make sure Apache JMeter is installed and configured in the system PATH.

JMeter tests can be executed in non-GUI mode using the following commands.

**Functional Test:**

```bash
jmeter -n -t "JMeter/Functional_get_post.jmx" -l "functional_results.jtl"
```

**Baseline Test:**

```bash
jmeter -n -t "JMeter/01_Baseline_Test.jmx" -l "baseline_results.jtl"
```

**Load Test:**

```bash
jmeter -n -t "JMeter/02_load_test.jmx" -l "load_results.jtl"
```

**Spike Test:**

```bash
jmeter -n -t "JMeter/03_Spike_Test.jmx" -l "spike_results.jtl"
```

**Endurance Test:**

```bash
jmeter -n -t "JMeter/04_endurance_test.jmx" -l "endurance_results.jtl"
```

These commands save the test results as JTL files in the current project directory.

## 9. Generate HTML Dashboard Reports

After executing a JMeter test, an HTML dashboard can be generated using its JTL file.

Example:

```bash
jmeter -g "baseline_results.jtl" -o "baseline_report"
```

The HTML dashboard contains graphs and performance details such as response time, throughput, error percentage and percentiles.

## 10. Jenkins Integration

The project includes:

- Jenkins Freestyle job.
- Jenkins Pipeline job.
- GitHub repository integration.
- Selenium and JMeter test execution.
- Test result and artifact archiving.

Screenshots of build execution, console output, configurations and archived artifacts are available in the `evidence/screenshots` folder.

## 11. Documentation and Evidence

The `documentation` folder contains:

- JMeter Test Plan.
- Performance Testing Test Scenarios and Test Cases.

The `evidence/screenshots` folder contains Jenkins Freestyle and Pipeline execution screenshots.

## 12. Project Outcome

Through this project, I got practical experience in Selenium automation, API testing, performance testing and Jenkins integration.

I also learned how to execute tests through the command line, generate reports and manage project files using GitHub.

## Author

Sapna Shah

**GitHub Repository:**  
https://github.com/sapnashah14/DevOps-QA-Automation-Testing-Project
