ABAC Demo (Free / Premium / Pro)

This small Spring Boot application demonstrates attribute-based access control (ABAC) using a Tier attribute (FREE, PREMIUM, PRO).

Users (in-memory):
- freeUser / password -> TIER_FREE
- premiumUser / password -> TIER_PREMIUM
- proUser / password -> TIER_PRO

Auth:
- Form-based login at `/login`
- Logout via POST `/logout` (there is a "Sign out" button on the home page)

Endpoints:
- GET /              -> home page with links + sign out
- GET /data/free     -> requires FREE
- GET /data/premium  -> requires PREMIUM
- GET /data/pro      -> requires PRO
- GET /data/dataset  -> returns the dataset records visible to the authenticated user (records are tagged with a Tier)

Dataset behavior:
- Records have a Tier attribute. The endpoint `/data/dataset` returns only records the current user's tier allows:
  - freeUser: sees only FREE records
  - premiumUser: sees FREE and PREMIUM records
  - proUser: sees FREE, PREMIUM and PRO records

Build & run (Maven):

1. mvn clean package
2. mvn spring-boot:run

Or run `AbacDemoApplication` from IntelliJ.

After starting the application, open your browser and go to [http://localhost:8080](http://localhost:8080). You should see basic info and links.

Sample browser flow:

1. Open http://localhost:8080/login
2. Sign in as one of the demo users (password: `password`)
3. Use the home page button to view `/data/dataset`
4. Click "Sign out" to switch accounts

# Dataset examples

# free user sees only FREE records
curl -u freeUser:password http://localhost:8080/data/dataset
# premium user sees FREE and PREMIUM
curl -u premiumUser:password http://localhost:8080/data/dataset
# pro user sees all tiers
curl -u proUser:password http://localhost:8080/data/dataset

Tests:
- mvn test

Notes:
- Passwords are stored with NoOpPasswordEncoder for the demo. Use BCryptPasswordEncoder for production.
- This demo uses method-level security and an AbacService bean for attribute comparisons.
