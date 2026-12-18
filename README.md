# Employee Management System (SE423L Task 11)

A Maven-based Java application with JUnit 5 unit tests and a GitHub Actions CI/CD pipeline for **SE423: Software Construction and Development**.

**Author:** Abdullah Rashid (`Abdrash12`)  
**Repository:** https://github.com/Abdrash12/employee-management-system

## Features

- `Employee` model storing employee name and monthly salary with validation (rejects empty names, zero/negative salaries, `NaN`, and `Infinite` values).
- `calculateAnnualSalary()` computes `monthlySalary * 12`.
- `calculateBonus()` applies:
  - **10%** bonus for monthly salary below `Rs. 100,000`
  - **15%** bonus for monthly salary of `Rs. 100,000` or more
- **9 JUnit 5 unit tests** verifying annual salary, bonus brackets, exact threshold boundaries (`99,999` vs `100,000`), and invalid salary exceptions.
- **GitHub Actions CI/CD workflow** (`.github/workflows/maven-ci.yml`) running `mvn -B clean package` on every push and pull request to `main`.

## Maven Commands

```bash
mvn clean
mvn compile
mvn test
mvn package
```

Run the packaged JAR:

```bash
java -jar target/employee-management-system-1.0-SNAPSHOT.jar
```

## CI Pipeline Failure & Recovery Test

1. Change `HIGH_BONUS_RATE` in `src/main/java/com/ems/Employee.java` from `0.15` to `0.20`, commit, and push to `main`. Confirm the workflow fails in the **Actions** tab.
2. Restore `HIGH_BONUS_RATE` back to `0.15`, commit, and push to `main`. Confirm the workflow passes.
