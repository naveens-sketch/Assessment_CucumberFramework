# Quick Start Guide

## Run Tests in 3 Steps

1. **Clone & Setup**
```bash
   git clone <
https://github.com/Naveens-source/Assessment_CucumberFramework.git>
   cd orangehrm
   mvn clean install
mvn test

# Run smoke tests only
mvn test -Dcucumber.filter.tags="@smoke"

# Run regression tests
mvn test -Dcucumber.filter.tags="@regression"

# Run specific scenario
mvn test -Dcucumber.filter.tags="@e2e"

# Run multiple tags (OR condition)
mvn test -Dcucumber.filter.tags="@smoke or @regression"

# Run combined tags (AND condition)
mvn test -Dcucumber.filter.tags="@regression and @employee"

Run Specific Feature File
bashmvn test -Dcucumber.features="src/test/resources/features/Login.feature"

Run with Different Browser
bashmvn test -Dbrowser=firefox


Run in Headless Mode
bashmvn test -Dheadless=true
