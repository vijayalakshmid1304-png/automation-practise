
# Selenium + Maven Java automation (minimal)

Prerequisites
- Java JDK 11 or newer installed and `JAVA_HOME` set
- Maven installed and on `PATH`
- Chrome browser installed (WebDriverManager will download ChromeDriver automatically)

Quick start (PowerShell)
```powershell
# confirm Java
java -version

# confirm Maven
mvn -v

# run the main class using the exec plugin (configured in pom.xml)
mvn exec:java

# or run explicitly by main class
mvn exec:java -Dexec.mainClass=com.example.automation.SimpleSeleniumTest

# if you have TestNG tests, run them with
mvn test
```

Notes
- JUnit has been removed; TestNG is added as the test framework dependency.
- The project uses WebDriverManager to fetch the Chromedriver binary automatically.
- To run a visible browser from the `main`, remove or comment out the `--headless` option.
