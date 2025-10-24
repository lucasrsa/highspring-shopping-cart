# Highspring Shopping Cart

A simple in-memory shopping cart system implemented in Java, featuring catalog management, category-based discounts, and automated checkout calculations. Designed for demonstration.

---

## Table of Contents


- [Features](#features)
- [Technologies](#technologies)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Testing](#testing)
- [Design Notes](#design-notes)
- [License](#license)


---

## Features

- Add items to a shopping cart by name and quantity

- Supports category-based discounts

- Calculates subtotal, sales tax, and total cost

- Catalog and categories managed in-memory

- Automated unit and integration tests using JUnit 5 and Mockito

---

## Technologies

- Java 11

- OpenJDK (64-bit)

- Maven

- JUnit 5 (unit testing)

- Mockito (mocking dependencies)

- Lombok (getter/setter and constructors)

---

## Getting Started

1. Clone the repository:

```shell
git clone https://github.com/lucasrsa/highspring-shopping-cart.git
cd highspring-shopping-cart
```

2. Build the project:

```shell
mvn clean install
```

3. Run the compiled JAR:

```shell
java -jar target/highspring-shopping-cart-1.0-SNAPSHOT.jar
```

---

## Usage

Example usage of `ShoppingCartService`:

```java
CategoryRepository categoryRepository = new CategoryRepository();
CatalogRepository catalogRepository = new CatalogRepository(categoryRepository);
ShoppingCartService cartService = new ShoppingCartService(catalogRepository);

cartService.addItem("Poutine", 2);
cartService.addItem("Maple Syrup", 1);

TotalDTO total = cartService.checkout();
cartService.showTotal(total);
```

Expected output (CAD, formatted):

```java
Subtotal (before tax): 35,75 $
Sales tax amount: 3,04 $
Total cost (after tax): 38,79 $
```

---

## Testing

- Unit tests: JUnit 5 covering domain models, repositories, and service logic

- Mockito: Used to mock dependencies and isolate ShoppingCartService

- Coverage: Tests include success and failure cases, discount application, subtotal & tax calculation

Run all tests via:

```shell
mvn test
```

---

## Design Notes

- Repositories are in-memory maps simulating a database

- Discounts are applied per category (percentage-based)

- ShoppingCartService handles cart state and checkout calculations

- DTOs (e.g., `TotalDTO`) are simple, immutable data carriers

- Lombok reduces boilerplate for getters, setters, constructors

---

## License

This project is released under the MIT License.









