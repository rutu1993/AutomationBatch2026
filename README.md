# AutomationTesting

A Java Maven project demonstrating browser automation with Microsoft Playwright.

## Project Overview

The `testbrowser` application:

1. Starts a Chromium browser in non-headless mode.
2. Opens Google.
3. Types `hello automation welcome` into the Google search box.
4. Writes the search text to `hello-automation.txt`.
5. Displays the text in the console and closes the browser.

## Technologies Used

- Java
- Maven
- Microsoft Playwright
- Selenium
- TestNG

## Prerequisites

- Java JDK 17 or newer
- Maven 3.8 or newer
- Internet connection
- Chromium installed or Playwright browser binaries

## Setup

```powershell
mvn clean install
mvn exec:java -Dexec.mainClass=testcases.testbrowser
```

To install the Playwright browser binaries, run:

```powershell
mvn exec:java -e -D exec.mainClass=com.microsoft.playwright.CLI -D exec.args="install"
```

## Run in Eclipse

1. Open the project in Eclipse.
2. Run `testbrowser.java` as a Java application.
3. Allow the Chromium browser window to open.

## Output

The project creates `hello-automation.txt` containing:

```text
hello automation welcome
```

## Repository

https://github.com/rutu1993/AutomationBatch2026.git
