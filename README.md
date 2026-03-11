# Localift Backend

Kotlin + Ktor backend for Localift AI-powered local business marketing platform.

## Architecture

```
API Routes
├── /api/audit          → Business audit (AI diagnosis)
├── /api/reviews        → Review management + AI replies
├── /api/sites          → AI website generation
├── /api/content        → Social/Blog/Google Post generation
├── /api/webhooks       → Stripe webhooks
└── /health             → Health check

Services
├── OpenAIService       → GPT-4o-mini for all AI tasks
├── ReviewService       → Google/Yelp review management
├── SiteService         → AI website generation
└── ContentService      → Social + Blog + Google Post generation

Cron Jobs
├── Every 6h: Fetch new reviews for all customers
└── Weekly: Generate content for all customers
```

## Setup

1. Copy `.env.example` to `.env` and fill in keys
2. `./gradlew run`
3. Server starts at http://localhost:8080

## Deploy

```bash
# Railway
railway up

# Docker
docker build -t localift-backend .
docker run -p 8080:8080 --env-file .env localift-backend
```

## API Examples

```bash
# Health check
curl http://localhost:8080/health

# Run audit
curl -X POST http://localhost:8080/api/audit \
  -H "Content-Type: application/json" \
  -d '{"businessName":"Joe Pizza","city":"Austin, TX"}'

# Generate site
curl -X POST http://localhost:8080/api/sites/generate \
  -H "Content-Type: application/json" \
  -d '{"businessName":"Glow Salon","industry":"beauty","city":"LA","services":["Haircut","Color","Nails"]}'

# Generate social post
curl -X POST http://localhost:8080/api/content/social \
  -H "Content-Type: application/json" \
  -d '{"businessName":"Joe Pizza","industry":"restaurant","city":"Austin"}'
```
