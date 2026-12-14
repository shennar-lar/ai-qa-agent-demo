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
