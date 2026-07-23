# simple-demo-service

A minimal, standalone Spring Boot REST service — no Eureka, no config server,
no dependencies on other services. Built specifically to be a clean, simple
target for practicing Harness CI/CD pipelines.

## Endpoints
- `GET /` — plain text confirmation the app is running
- `GET /hello` — JSON response, used as the JMeter load-test target
- `GET /actuator/health` — health check (from Spring Boot Actuator)

## Local build & run (on your VM)

```bash
mvn clean package -DskipTests
docker build -t simple-demo-service:latest .
docker run -d -p 8080:8080 --name simple-demo-service simple-demo-service:latest
curl http://localhost:8080/hello
```

## Push to Azure Container Registry

Two separate commands — deliberately NOT using `docker build --push`,
since that requires buildx/BuildKit which caused problems before:

```bash
az acr login --name petclinicacr1234
docker tag simple-demo-service:latest petclinicacr1234.azurecr.io/simple-demo-service:latest
docker push petclinicacr1234.azurecr.io/simple-demo-service:latest
```

## Push this repo to your own GitHub

```bash
git init
git add .
git commit -m "Initial commit - simple demo service"
git branch -M main
git remote add origin https://github.com/<your-username>/simple-demo-service.git
git push -u origin main
```

## JMeter

Test plan is at `src/test/jmeter/simple_app_test_plan.jmx`. Run it against
any deployed instance:

```bash
jmeter -n -t src/test/jmeter/simple_app_test_plan.jmx \
  -Jhost=<vm-public-ip> -Jport=8080 \
  -l results.jtl -e -o report
```
