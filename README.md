ABAC Demo (Free / Premium / Pro)

This small Spring Boot application demonstrates attribute-based access control (ABAC) using a Tier attribute (FREE, PREMIUM, PRO).

It uses **Apache Cassandra** to store dataset records. Each record has a `tier` attribute, and the UI/API only returns records the current user's tier allows.

Users (in-memory):
- freeUser / password -> TIER_FREE
- premiumUser / password -> TIER_PREMIUM
- proUser / password -> TIER_PRO

Auth:
- Form-based login at `/login`
- Logout via POST `/logout` (there is a "Sign out" button in the navbar)

Navigation:
- GET /       -> home page
- GET /data   -> dataset chooser page

Simple dataset:
- GET /data/simple/dataset  -> dataset records visible to the authenticated user (filtered by tier)
- GET /data/simple/free     -> requires FREE (shows FREE records)
- GET /data/simple/premium  -> requires PREMIUM (shows PREMIUM records)
- GET /data/simple/pro      -> requires PRO (shows PRO records)

Standard dataset:
- GET /data/standard/dataset
- GET /data/standard/free
- GET /data/standard/premium
- GET /data/standard/pro

Dataset behavior (simple dataset):
- Records have a Tier attribute. The page `/data/simple/dataset` returns only records the current user's tier allows:
  - freeUser: sees only FREE records
  - premiumUser: sees FREE and PREMIUM records
  - proUser: sees FREE, PREMIUM and PRO records

Dataset behavior (standard dataset):
- Records have a Tier attribute. The page `/data/standard/dataset` returns only records the current user's tier allows:
  - freeUser: sees only FREE records
  - premiumUser: sees FREE and PREMIUM records
  - proUser: sees FREE, PREMIUM and PRO records
  
Cassandra (local dev)

The application expects a local Cassandra running on `127.0.0.1:9042` with:
- keyspace: `abac_demo`
- table: `dataset_record (id int PRIMARY KEY, name text, tier text)`

Start Cassandra (Docker Compose):

1. `docker compose up -d`
2. Wait ~30-60 seconds for Cassandra to become ready.

Build & run (Maven):

1. `mvn clean package`
2. `mvn spring-boot:run`

Or run `AbacDemoApplication` from IntelliJ.

After starting the application, open your browser and go to http://localhost:8080

Sample browser flow:

1. Open http://localhost:8080/login
2. Sign in as one of the demo users (password: `password`)
3. Go to `/data` and select **Simple dataset**
4. Click "Sign out" to switch accounts

Tests:
- `mvn test`

Notes:
- Passwords are stored with NoOpPasswordEncoder for the demo. Use BCryptPasswordEncoder for production.
- This demo uses method-level security and an AbacService bean for attribute comparisons.
