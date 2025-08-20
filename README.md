

-----

# Fast Product Lookup API with Redis Caching

This project is a Spring Boot application that demonstrates the use of Redis as a high-performance cache to optimize a RESTful API. The application manages a list of products, simulating a slow database lookup and showcasing the dramatic performance improvement achieved by implementing a caching layer.

The core of this project is to highlight the difference in response time when fetching data from a primary database (MySQL) versus fetching it from an in-memory cache (Redis). It serves as a practical example of the concepts covered in Session 16: Redis & Caching.

## Key Features

  * **RESTful API:** A fully functional API for performing CRUD (Create, Read) operations on products.
  * **Performance Simulation:** An artificial delay is introduced in the service layer to simulate a slow database query, making the need for caching evident.
  * **Redis Caching:** Utilizes Spring Boot's caching abstraction with `@Cacheable` to automatically cache the results of slow database calls.
  * **Database Integration:** Uses Spring Data JPA and Hibernate to connect to and interact with a MySQL database.
  * **Exception Handling:** Demonstrates proper handling of potential runtime exceptions, such as when a product is not found.

-----

## Technologies Used

  * **Java 17**
  * **Spring Boot 3**
  * **Spring Web:** For building the REST API.
  * **Spring Data JPA:** For database interaction.
  * **Spring Data Redis:** For Redis integration and caching.
  * **Hibernate:** As the JPA implementation.
  * **MySQL:** As the primary relational database.
  * **Redis:** As the in-memory cache.
  * **Maven:** For project and dependency management.

-----

## Getting Started

### Prerequisites

  * Java JDK 17 or later
  * Apache Maven
  * MySQL Server
  * Redis Server
  * An API client like Postman

### Installation & Setup

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/your-username/your-repo-name.git
    cd your-repo-name
    ```

2.  **Configure the database:**

      * Create a new database in your local MySQL server (e.g., `product_db`).
      * Open the `src/main/resources/application.properties` file.
      * Update the `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` properties to match your MySQL setup.

3.  **Run the application:**

    ```bash
    mvn spring-boot:run
    ```

    The application will start on `http://localhost:8080`.

-----

## API Endpoints

| Method | Endpoint              | Description                                                                  |
| :----- | :-------------------- | :--------------------------------------------------------------------------- |
| `GET`    | `/api/products`       | Retrieves a list of all products.                                            |
| `GET`    | `/api/products/{id}`  | Retrieves a single product by its ID. **This endpoint is cached.** |
| `POST`   | `/api/products`       | Creates a new product. Provide a JSON body with `name` and `price`.          |
