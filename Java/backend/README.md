# MEC030 Backend

This is the backend for the MEC030 Merchandising General Information system, built with Java Spring Boot and MongoDB.

## Features
- RESTful APIs for managing corporate items
- MongoDB integration (Spring Data MongoDB)
- Input validation and error handling
- Database is dropped and reseeded with sample data on every startup (for dev/demo)
- Proper HTTP status codes and error messages

## Getting Started

### Prerequisites
- Java 17+
- Maven
- MongoDB running locally on `mongodb://localhost:27017`

### Setup
1. Clone the repository or copy the backend folder into your workspace.
2. Navigate to the `backend` directory.
3. Run `mvn spring-boot:run` to start the backend server.
   - The server will start on `http://localhost:8080`.
   - The database will be seeded with sample items.

### API Endpoints
- `GET /api/items` - List all items
- `GET /api/items/{cic}` - Get item by Corporate Item Code (CIC)
- `POST /api/items` - Create a new item
- `PUT /api/items/{cic}` - Update an item by CIC
- `DELETE /api/items/{cic}` - Delete an item by CIC

### Development Notes
- All data is dropped and reseeded on every backend startup (see `DatabaseSeeder`).
- Input validation is enforced; errors return HTTP 400 with details.
- Duplicate CIC or UPC returns HTTP 409 Conflict.
- See `Item.java` for the data model.

---

For questions or to extend the model, see the comments in the code and the original specification in `part1.txt`. 