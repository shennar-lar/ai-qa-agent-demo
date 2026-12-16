# ai-qa-agent-demo
Demo
# 🤖 Autonomous AI QA Gatekeeper (CI/CD Pipeline)

An automated Quality Assurance review agent built with GitHub Actions and Google's Generative AI SDK. This tool acts as an autonomous gatekeeper on pull requests, analyzing code diffs for missing edge cases, business logic defects, and recommending automated test coverage prior to staging deployments.

---

## 🚀 Key Features
- **Shift-Left Defect Prevention:** Automatically inspects git diffs on PR creation/synchronization to detect high-risk logic flaws before human review.
- **QA Boundary & Edge-Case Analysis:** Evaluates numerical boundaries, negative logic, currency/floating-point risks, and null handling.
- **Automated Test Scaffolding:** Generates actionable unit and integration test scenarios (happy path, boundary value analysis, negative testing) directly in PR comments.
- **Zero-Cost Serverless Execution:** Runs natively inside GitHub Actions using Gemini's API.

---

## 🛠️ Tech Stack
- **CI/CD:** GitHub Actions
- **AI / LLM:** Google GenAI SDK (`gemini-3.5-flash-lite`)
- **Runtime:** Python 3.11
- **Target Application:** Java

---

## 📸 Sample Agent Output
The agent intercepts code changes and posts actionable QA feedback:

> **Example PR Feedback:**
> - ⚠️ **Bug Detected:** Passing a negative cart total or discounts > 100% leads to negative totals or accidental credits.
> - ⚠️ **Precision Risk:** Highlighted precision inaccuracies when using `double` for currency instead of `BigDecimal`.
> - 🧪 **Test Suggestions:** Suggested parameterized tests for boundary inputs (`0.0`, `100.0`, `-50.0`).

---

## ⚙️ How It Works
1. A developer creates a PR against `main`.
2. The GitHub Action workflow is triggered on `pull_request` events.
3. The runner extracts the git diff between the target branch and the PR branch.
4. The diff is passed to the AI QA Agent instructed with Senior QA Architect heuristics.
5. The agent formulates structured review notes and posts them directly back to the PR via the GitHub REST API.


## 🎭 Part 2: AI-Assisted E2E UI Automation (Java + Playwright + TestNG)

In addition to the CI/CD PR review agent, this repository includes live end-to-end browser tests generated and refined using an AI coding agent directly inside IntelliJ IDEA.

### What It Tests (`src/test/java/SauceDemoTest.java`)
- **Target App:** `https://www.saucedemo.com/`
- **Covered Flow:**
  1. Log in with standard test credentials
  2. Sort inventory items by price (low to high)
  3. Add the cheapest item to the shopping cart
  4. Complete checkout and assert the order confirmation message

### UI Test Tech Stack
- **Language & Build:** Java, Maven (`pom.xml`)
- **Browser Automation:** Microsoft Playwright (`1.65.2`)
- **Test Runner & Assertions:** TestNG (`7.10.2`)

### How to Run Locally
1. Clone the repo and open it in **IntelliJ IDEA**.
2. Reload Maven dependencies from `pom.xml`.
3. Open `src/test/java/SauceDemoTest.java` and click the green **Run** arrow next to `purchaseCheapestItem()` *(Playwright automatically downloads Chromium on the first run)*.

### 🧠 AI Failure Triage & Non-Destructive Remediation Architecture
This framework enforces structured, human-in-the-loop AI workflows using repository-level constraints (`AGENTS.md`) and specialized agent playbooks:
- **Deterministic Root-Cause Taxonomy:** Classifies execution failures into mutually exclusive states (`FUNCTIONAL_REGRESSION`, `DOM_SELECTOR_DRIFT`, `TRANSIENT_FLAKINESS`) via Playwright `TimeoutError` vs. TestNG `AssertionError` boundary analysis.
- **Assertion Invariance Guardrails:** Strictly prohibits mutating or weakening verification contracts (`Assert.*`) during locator remediation to prevent masking real application defects.
- **Semantic Locator Equivalence:** Constrains automated selector updates to matching ARIA roles, functional intent, and container scope, requiring PR diff inspection prior to merge.
