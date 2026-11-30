# E-YOUTH Learning Platform — UI Test Automation Suite

Automated end-to-end UI testing framework for the [**EYouth Learning Platform**](https://eyouthlearning.com), built using **Java**, **Selenium WebDriver**, **TestNG**, and **Maven** following the **Page Object Model (POM)** design pattern.

---

## 🎯 Scope & Automated Test Modules

| Module | Test Class | Locator / Page Class | Covered Flows |
| :--- | :--- | :--- | :--- |
| **User Authentication** | `UserLogin.java` | `LOC_Login.java` | Valid/invalid sign-in flows and authentication assertions |
| **Password Recovery** | `Reset_password.java` | `ResetPassword_Loc.java` | Password reset request & validation workflow |
| **Course Enrollment** | `courseEnrollment.java` | `C_enrollmentLoc.java` | Browsing and enrolling in courses |
| **Content Access** | `Content_access.java` | `ContentAccess_Loc.java` | Accessing enrolled course materials & lessons |
| **Language Setup** | — | `LanguageSetup_Loc.java` | Platform language switching locators |

---

## 🛠️ Tech Stack

- **Language:** Java (JDK 23)
- **Browser Automation:** Selenium WebDriver (`4.32.0`) — ChromeDriver
- **Test Runner & Assertions:** TestNG (`7.11.0`)
- **Build & Dependency Management:** Apache Maven (`pom.xml`)
- **Design Pattern:** Page Object Model (POM) — separating UI locators from test logic

---

## 📂 Project Structure

```text
E_youth/
├── pom.xml
└── src/
    └── test/
        └── java/
            ├── LOC_Login.java
            ├── UserLogin.java
            ├── ResetPassword_Loc.java
            ├── Reset_password.java
            ├── C_enrollmentLoc.java
            ├── courseEnrollment.java
            ├── ContentAccess_Loc.java
            ├── Content_access.java
            └── LanguageSetup_Loc.java
```

---

## 🚀 Getting Started

### Prerequisites
- **Java JDK 23** (or compatible JDK)
- **Apache Maven 3.8+**
- **Google Chrome** installed

### Run the Tests
1. Clone the repository:
   ```bash
   git clone https://github.com/anass123456-png/E_youth.git
   cd E_youth
   ```
2. Install dependencies and run the test suite:
   ```bash
   mvn clean test
   ```
   Or open the project in **IntelliJ IDEA** and run any TestNG test class under `src/test/java/`.

---

## 📎 Related Manual QA Artifacts
Looking for the SRS-based manual test cases and bug reports for E-YOUTH? Check out the [Manual QA Testing Portfolio](https://github.com/anass123456-png/manual-project-s-1).

## 👤 Author
**Anas Afifi** — Software Test Engineer (Manual & Automation)  
[LinkedIn](https://www.linkedin.com/in/anas-afifi-904270346/) • [Email](mailto:anas.kamel.afifi@gmail.com)
