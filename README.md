# SpringSkill8 - JPQL & Query Methods

## Setup
1. Update `application.properties` with your MySQL password
2. Import as Maven project in Eclipse
3. Run `SpringSkill8Application.java`

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /products | All products |
| POST | /products | Add product |
| GET | /products/category/{category} | By category |
| GET | /products/filter?min=&max= | By price range |
| GET | /products/sorted | Sorted by price |
| GET | /products/expensive/{price} | Above price |

## Sample URLs
- http://localhost:8080/products
- http://localhost:8080/products/category/Electronics
- http://localhost:8080/products/filter?min=1000&max=15000
- http://localhost:8080/products/sorted
- http://localhost:8080/products/expensive/10000
