# SecureBank App

A small demonstration banking application for the CYB204 DevSecOps portfolio.

## Pages
- Login demonstration page
- Transfer demonstration page
- Health endpoint

## Local run
```bash
mvn clean test package
java -jar target/securebank-app-1.0.0.jar
```

Open http://localhost:8080

## Security pipeline
The GitHub Actions workflow performs:
1. Maven build
2. Unit tests
3. Dependency review
4. Docker image build
5. Application startup
6. OWASP ZAP baseline scan
7. Optional SonarCloud SAST when `SONAR_TOKEN` is configured
