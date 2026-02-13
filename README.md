# 🛠 Amazon Automation Framework

This is a **Selenium + TestNG + Maven automation framework** for testing the Amazon website.  
The framework includes cart operations, checkout scenarios, and price validation. All test results are generated using **Allure reporting**.

---

## ⚙ Tools & Technologies Used

- **Java 21** – Programming language  
- **Maven** – Dependency and build management  
- **Selenium WebDriver** – Browser automation  
- **TestNG** – Test execution and assertions  
- **Allure** – Test reporting and visualization  
- **ChromeDriver** – Chrome browser automation  
- **Git & GitHub** – Version control  
- **IntelliJ IDEA** – IDE  

---

## 📂 Project Structure

project-name/
├─ src/main/java/pages/ # Page Object classes
├─ src/main/java/base/ # Base classes (BasePage, BaseTest)
├─ src/test/java/tests/ # Test classes
├─ src/test/resources/ # Test data and TestNG XML
├─ pom.xml # Maven dependencies
├─ .gitignore
└─ README.md


---

## ⚡ How to Set Up the Framework

1. **Clone the project**

```bash
git clone <your-repo-url>
cd project-name
```

2. **Install Maven dependencies

```bash
mvn clean install
```

3. Set your credentials

- Open LoginPage.java (or the class where login is handled)
- Replace the placeholders with your Amazon email and password:

 ```java
.enterEmail("your_email@example.com")
.enterPassword("your_password")
```

⚠️ Do not commit your credentials to GitHub.
Consider using environment variables or a separate config file for production.

4. Run the tests
Using TestNG XML:

```bash
mvn test
```
Or directly from IntelliJ IDEA by right-clicking a test class → Run

5. View Allure Reports
- After running tests, generate the report:

  ```bash
  allure serve allure-results
  ```
The report will open in your browser showing test execution results, passed/failed steps, and screenshots if attached.

🧪 Features Implemented
- Login with credentials
- Navigate Amazon menus and filters
- Add products below a specified price to cart
- Validate cart total against checkout page
- Select payment method (Cash on Delivery)
- Allure reporting for detailed insights
  




