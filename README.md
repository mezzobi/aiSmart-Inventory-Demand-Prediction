# aiSmart Inventory & Demand Prediction

A working Spring Boot inventory platform with sales, purchases, supplier, restock, prediction, and analytics modules.

## Requirements
- JDK 17+
- Maven 3.9+
- Python 3.10+
- MySQL 8+ (optional; H2 is the default local database)

## Run the Spring Boot application
```bash
./mvnw spring-boot:run
# or: mvn spring-boot:run
```

Open http://localhost:8080.
Demo login: `admin` / `admin123`.

## Run the FastAPI ML service
```bash
cd ml-service
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
uvicorn main:app --reload --port 8000
```

ML documentation: http://localhost:8000/docs

## MySQL configuration
Set environment variables:
```bash
export DB_URL='jdbc:mysql://localhost:3306/aismart_inventory?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME='aismart'
export DB_PASSWORD='your-password'
export ML_API_URL='http://localhost:8000'
export ML_API_KEY='change-me'
```

Create the database:
```sql
CREATE DATABASE aismart_inventory CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

## API overview
- `GET /api/health`
- `GET /api/products`
- `POST /api/products`
- `POST /api/inventory/{id}/adjust?quantity=10&type=PURCHASE`
- `POST /api/sales`
- `POST /api/purchases`
- `POST /api/purchases/{id}/receive`
- `GET /api/restock`
- `POST /api/predictions/{productId}?horizon=30`
- `GET /api/analytics/dashboard`
- `POST /api/assistant`