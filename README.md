# URL Shortener

A simple URL shortener service built with Spring Boot.

## How to Run

1. **Requirements**: Java 17+
2. **Start the application**:
   ```bash
   ./gradlew bootRun
   ```
3. **Access the service** at: `http://localhost:8080`

## How to Use

### 1. Create a short URL
```bash
curl -X POST "http://localhost:8080/api/url/generate-short-url" \
  -H "Content-Type: application/json" \
  -d "\"https://example.com\""
```

### 2. Use the short URL
Just open in browser or use curl:
```bash
curl -L "http://localhost:8080/abc123"
```
