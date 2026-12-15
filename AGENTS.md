# QA Automation Rules (Java + Playwright + TestNG)
1. Write ONLY the exact number of tests requested—never add extra unrequested tests.
2. Always include clear TestNG assertions (verify confirmation text or error messages).
3. Never use `Thread.sleep()`. Use Playwright locators and built-in auto-waiting.
4. Do not run terminal commands; let the user run tests in IntelliJ.