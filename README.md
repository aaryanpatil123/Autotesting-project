# Autotesting-project
1. Project Introduction:

SauceDemo Automation Testing is a web application automation project developed using Java, Selenium WebDriver, TestNG and Maven.
The main objective of this project is to automate the important functionalities of the SauceDemo e-commerce website and verify that the application works as expected.
This project covers functional testing of different application modules, including Login, Home Page, Product, Cart, Checkout and Logout.
The project follows a modular automation testing approach with reusable code, organized test classes and automated test execution using TestNG.

2. Application Under Test:

Application Name: SauceDemo
Website URL: https://www.saucedemo.com/

3. Technology Stack:

Technology	                                    Purpose
Java 17                  	              Programming language
Selenium WebDriver 4.39.0                	Browser automation
TestNG 7.11.0	                             Test framework
Maven	                               Dependency and build management
Eclipse IDE                            	Development environment
Google Chrome	                            Browser for testing
GitHub                                 	Source code repository

4. How to Run the Project:
   
Prerequisites:
Before running the project, make sure the following software is installed:
- Java JDK 17
- Eclipse IDE
- Google Chrome browser
- Maven
- TestNG plugin for Eclipse
Execution Steps:
1. Clone or download the GitHub repository.
2. Open Eclipse IDE.
3. Select File → Import.
4. Select Existing Maven Projects.
5. Browse and select the project folder.
6. Click Finish.
7. Right-click the project.
8. Select Maven → Update Project.
9. Open testng.xml.
10. Right-click and select Run As → TestNG Suite.
11. The Chrome browser will launch and execute the automation test cases.
12. Check the TestNG execution results after completion.

5. Testing Approach:
   
The project follows a structured functional automation testing approach:
1. Identify application modules.
2. Prepare test scenarios.
3. Develop Selenium automation scripts.
4. Execute test cases using TestNG.
5. Verify actual results against expected results.
6. Record defects when identified.
7. Prepare test execution and bug reports.

6.project structure:

SauceDemoAutomation/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── saucedemo/
│       │           └── tests/
│       │               ├── BaseTest.java
│       │               ├── LoginTest.java
│       │               ├── HomePageTest.java
│       │               ├── ProductTest.java
│       │               ├── CartTest.java
│       │               ├── CheckoutTest.java
│       │               └── LogoutTest.java
│       │
│       └── resources/
│           └── testng.xml
│
├── test-output
├── pom.xml
└── README.md

7.Author:

Project Name: SauceDemo Automation Testing

Project Type: Web Application Automation Testing

Testing Type: Functional Testing

Automation Framework: Selenium WebDriver with TestNG

Build Tool: Maven

Created By: Aryan Patil

Thank you for visiting my project repository!
