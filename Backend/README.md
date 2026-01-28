# Product Management Backend API

Spring Boot REST API with MongoDB for Product Management System.

## 🚀 Tech Stack

- **Java**: 21
- **Spring Boot**: 3.3.0
- **MongoDB**: Latest
- **Maven**: 3.9+
- **Lombok**: For boilerplate reduction
- **ModelMapper**: For DTO mapping
- **Swagger/OpenAPI**: API documentation

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.9+
- MongoDB 6.0+ (running locally or MongoDB Atlas)

## 🛠️ Setup & Installation

### 1. Install MongoDB

**Option A: Local MongoDB**
```bash
# Windows (with Chocolatey)
choco install mongodb

# Start MongoDB service
net start MongoDB
```

**Option B: MongoDB Atlas (Cloud)**
- Create free account at https://www.mongodb.com/cloud/atlas
- Create a cluster
- Get connection string
- Update `application.yml` with your connection string

### 2. Configure Application

Update `src/main/resources/application.yml`:

```yaml
spring:
  data:
    mongodb:
      uri: mongodb://localhost:27017/product_management
      # Or for Atlas:
      # uri: mongodb+srv://username:password@cluster.mongodb.net/product_management
```

### 3. Build the Project

```bash
cd backend-api
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The API will start on: `http://localhost:8080/api`

## 📚 API Documentation

Once running, access Swagger UI at:
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **API Docs**: http://localhost:8080/api/v3/api-docs

## 🔗 API Endpoints

### Product CRUD Operations

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/products` | Create a new product |
| POST | `/products/bulk` | Create multiple products |
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get product by ID |
| PUT | `/products/{id}` | Update a product |
| DELETE | `/products/{id}` | Delete a product |

### Filter & Search

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products/status/{status}` | Get products by status (ACTIVE/INACTIVE) |
| GET | `/products/category/{category}` | Get products by category |
| GET | `/products/search?name={name}` | Search products by name |
| GET | `/products/filter?category={cat}&status={status}` | Filter by category and status |
| GET | `/products/low-stock?threshold={num}` | Get low stock products |
| GET | `/products/out-of-stock` | Get out of stock products |
| GET | `/products/price-range?minPrice={min}&maxPrice={max}` | Get products in price range |

### Analytics & Reports

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products/statistics` | Get comprehensive product statistics |
| GET | `/products/weekly-report` | Get weekly financial report |

## 📊 Request/Response Examples

### Create Product

**POST** `/api/products`

```json
{
  "name": "Laptop Pro 15",
  "category": "Electronics",
  "price": 1299.99,
  "stock": 15,
  "status": "ACTIVE"
}
```

**Response** (201 Created)
```json
{
  "id": "65abc123def456789",
  "name": "Laptop Pro 15",
  "category": "Electronics",
  "price": 1299.99,
  "stock": 15,
  "status": "ACTIVE",
  "dateAdded": "2026-01-21T10:30:00Z",
  "lastUpdated": "2026-01-21T10:30:00Z"
}
```

### Get Statistics

**GET** `/api/products/statistics`

**Response** (200 OK)
```json
{
  "totalProducts": 9,
  "activeProducts": 8,
  "inactiveProducts": 1,
  "lowStock": 2,
  "outOfStock": 1,
  "wellStocked": 6,
  "totalValue": 45678.90,
  "averagePrice": 245.67,
  "totalRevenuePotential": 42345.60,
  "totalCategories": 3,
  "categoryBreakdown": {
    "Electronics": 3,
    "Furniture": 4,
    "Stationery": 2
  },
  "totalStockUnits": 195,
  "averageStockPerProduct": 21
}
```

### Get Weekly Report

**GET** `/api/products/weekly-report`

**Response** (200 OK)
```json
{
  "currentWeek": {
    "productsAdded": 5,
    "totalValue": 12500.00,
    "avgPrice": 450.00,
    "totalStock": 85,
    "categories": 3,
    "startDate": "2026-01-19T00:00:00Z",
    "endDate": "2026-01-25T23:59:59Z"
  },
  "lastWeek": {
    "productsAdded": 4,
    "totalValue": 10000.00,
    "avgPrice": 380.00,
    "totalStock": 70,
    "categories": 2
  },
  "comparison": {
    "productsChange": 25.0,
    "valueChange": 25.0,
    "avgPriceChange": 18.42,
    "stockChange": 21.43
  },
  "last4Weeks": [...]
}
```

## 🗂️ Project Structure

```
backend-api/
├── src/
│   ├── main/
│   │   ├── java/com/beegex/productmgmt/
│   │   │   ├── ProductManagementApplication.java
│   │   │   ├── config/
│   │   │   │   ├── ModelMapperConfig.java
│   │   │   │   └── OpenApiConfig.java
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java
│   │   │   ├── dto/
│   │   │   │   ├── ProductDTO.java
│   │   │   │   ├── ProductStatsDTO.java
│   │   │   │   └── WeeklyReportDTO.java
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── model/
│   │   │   │   └── Product.java
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java
│   │   │   └── service/
│   │   │       ├── ProductService.java
│   │   │       └── impl/
│   │   │           └── ProductServiceImpl.java
│   │   └── resources/
│   │       └── application.yml
│   └── test/
└── pom.xml
```

## 🧪 Testing

Run tests:
```bash
mvn test
```

## 📦 Build for Production

```bash
mvn clean package -DskipTests
```

The JAR file will be in `target/product-management-api-1.0.0.jar`

Run the JAR:
```bash
java -jar target/product-management-api-1.0.0.jar
```

## 🔧 Environment Variables

You can override configuration with environment variables:

```bash
export SPRING_DATA_MONGODB_URI=mongodb://localhost:27017/product_management
export SERVER_PORT=8080
```

## 📝 Features

✅ Full CRUD operations  
✅ Advanced filtering and search  
✅ Product statistics dashboard  
✅ Weekly financial reports  
✅ MongoDB integration with indexes  
✅ Input validation  
✅ Global exception handling  
✅ Swagger/OpenAPI documentation  
✅ CORS enabled  
✅ Audit fields (dateAdded, lastUpdated)  
✅ DTO pattern for clean separation  
✅ Repository pattern  
✅ Service layer architecture  

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

Apache License 2.0
