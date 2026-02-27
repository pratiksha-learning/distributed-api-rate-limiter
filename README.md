# distributed-api-rate-limiter
Distributed API Rate Limiter built with Spring Boot and Redis implementing Token Bucket and Fixed Window algorithms with Docker support.

📌 Features

✅ Token Bucket Algorithm

✅ Fixed Window Algorithm

✅ Redis-backed distributed rate limiting

✅ Middleware-based request interception

✅ Centralized exception handling

✅ Configurable rate limits

✅ Dockerized setup

✅ Load-test ready

✅ Clean layered architecture



🏗 Architecture

    Client
    │
    ▼
    Spring Boot Application
    │
    ├── RateLimiterFilter (Intercepts Requests)
    │
    ├── RateLimiterService
    │      ├── TokenBucketRateLimiter
    │      └── FixedWindowRateLimiter
    │
    ▼
    Redis (Distributed Counter Store)


** Key Design Principles ** 

Stateless application instances

Shared Redis for distributed consistency

Atomic updates (Lua-ready design)

Middleware-based rate limiting

Centralized exception handling


⚙️ Algorithms Implemented

1️⃣ Token Bucket (Default)

Each client has a bucket with limited tokens

Tokens refill at a configured rate

Each request consumes one token

If no tokens available → request rejected (HTTP 429)

Advantages:

Smooth traffic handling

Handles bursts better than fixed window

Suitable for production APIs

2️⃣ Fixed Window

Allows N requests per time window

Uses Redis increment + expiration

Simpler but less accurate at window boundaries



🧠 Why Redis?

In-memory performance

Distributed support

Atomic operations

TTL support

Suitable for high throughput systems



📂 Project Structure
rate-limiter/
    `├── config/
    ├── controller/
    ├── limiter/
    ├── filter/
    ├── exception/
    ├── model/
    ├── Dockerfile
    ├── docker-compose.yml
    └── README.md`



🚀 How to Run
Prerequisites

Java 17+

Maven

Docker & Docker Compose

1️⃣ Build Application
mvn clean package

2️⃣ Run with Docker
docker-compose up --build


Application runs at:

http://localhost:8080

3️⃣ Test API
`curl -H "X-API-KEY: user1" http://localhost:8080/api/hello`


After exceeding configured limit:

HTTP 429 Too Many Requests



📊 Load Testing

Tested using Apache Bench:

`ab -n 1000 -c 50 -H "X-API-KEY: user1" http://localhost:8080/api/hello
`
Observed Behavior:

First N requests succeed

Excess requests return 429

Rate limit enforced consistently

No race conditions observed

Stable under concurrent load



🔒 Exception Handling

Custom RateLimitExceededException

Global exception handler using @RestControllerAdvice

Standardized error response format

Example response:

`{
"status": 429,
"error": "Too Many Requests",
"message": "API rate limit exceeded for this client"
}`



🐳 Docker Support

Includes:

Application container

Redis container

One-command startup

Ready for scaling multiple instances



📈 Scalability Design

Stateless Spring Boot instances

Shared Redis backend

Supports horizontal scaling

Easily deployable to Kubernetes



🔮 Future Improvements

🔄 Redis Lua scripts for atomic token updates

📊 Prometheus & Grafana metrics

🧩 Dynamic rate limits per user tier (Free/Premium)

🧪 Integration & unit test coverage

☁️ Kubernetes deployment (Helm support)

🚪 API Gateway integration

🔐 Authentication-based rate limiting

📉 Sliding Window Log implementation