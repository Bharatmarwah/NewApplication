📰 News Application

A Spring Boot–based News Aggregator Application that fetches the latest news from an external public API, caches the results using Redis for faster responses, and provides country-wise news through clean REST endpoints.

🚀 Features

🌍 Country-wise News — Fetch trending and latest news by country name (e.g., India, USA)

⚡ Redis Caching — Speeds up response time and reduces redundant external API calls

🔁 External API Integration — Uses a third-party news provider to get live updates

🧠 Smart Cache Invalidation — Automatically refreshes data after cache expiry

🧾 Structured Logging — Uses Logback for both console and rolling file logging

🧩 Modular Design — Clean separation between service, controller, and configuration layers

🏗️ Tech Stack
Layer	Technology
Backend Framework	Spring Boot
Cache	Redis
Language	Java
API Integration	RestTemplate
Logging	Logback
Build Tool	Maven
