# MealCraft — DDD + Clean Architecture + Modular Monolith

A minimal Java 21 Maven project demonstrating **three architectural patterns combined**:

- **Modular Monolith** — at the module level
- **Clean Architecture** — inside each module
- **Domain-Driven Design (DDD)** — in the domain layer

---

## 🏗️ Architecture Overview

```
┌─────────────────────────────────────────────────────────────────────┐
│                              app/                                    │
│                    (Spring Boot - wires everything)                  │
└─────────────────────────────────────────────────────────────────────┘
                                  │
        ┌─────────────────────────┼─────────────────────────┐
        │                         │                         │
        ▼                         ▼                         ▼
┌───────────────┐         ┌───────────────┐         ┌───────────────┐
│   planner/    │         │   recipes/    │         │   profiles/   │
│   (module)    │         │   (future)    │         │   (future)    │
└───────────────┘         └───────────────┘         └───────────────┘
```

---

## 1️⃣ Modular Monolith — Module Level

Each **bounded context** is a separate Maven module under `modules/`:

```
modules/
├── planner/          ← Meal planning bounded context
├── recipes/          ← (future) Recipe management
└── profiles/         ← (future) User dietary profiles
```

**Why?** Modules are independently deployable units. Today it's a monolith, tomorrow you can extract to microservices.

---

## 2️⃣ Clean Architecture — Inside Each Module

Each module follows **Clean Architecture layers**:

```
modules/planner/
├── planner-domain/        ← Core business logic (innermost)
├── planner-application/   ← Use cases + ports
├── planner-infra/         ← External adapters (DB, APIs)
└── planner-api/           ← REST controllers (outermost)
```

### Dependency Rule (points inward):

```
        ┌─────────────┐
        │  planner-api │  ──┐
        └─────────────┘    │
                           │
        ┌──────────────┐   │
        │ planner-infra│  ─┼──▶  ┌─────────────────────┐
        └──────────────┘   │     │ planner-application │
                           │     │   (use cases)       │
                           └────▶└─────────────────────┘
                                          │
                                          ▼
                                 ┌─────────────────┐
                                 │ planner-domain  │
                                 │ (pure, no deps) │
                                 └─────────────────┘
```

**Rule**: Domain depends on NOTHING. Everything else points inward.

---

## 3️⃣ Domain-Driven Design (DDD) — Domain Layer

DDD tactical patterns live in `planner-domain/`:

```java
// Aggregate Root
public record DayPlan(
    NutritionalPlan nutritionalPlan,  // Value Object
    List<Meal> dailyMeals             // Entity collection
) {}

// Value Objects (immutable, no identity)
public record Macros(int proteins, int carbs, int fat) {}
public record NutritionalPlan(String goal, int targetDailyCalories, String notes) {}

// Entities
public record Meal(String mealTime, int calories, Macros macros, List<FoodItem> foods) {}
public record FoodItem(String item, String quantity, String preparation, String notes) {}
```

**DDD Concepts Used:**
| Concept | Example |
|---------|---------|
| Aggregate Root | `DayPlan` |
| Value Object | `Macros`, `NutritionalPlan` |
| Entity | `Meal`, `FoodItem` |
| Port (interface) | `DayPlanProvider` |
| Use Case | `GetDayPlan` |

---

## 🚀 Quick Start

```bash
# Build
./mvnw clean compile

# Run
./mvnw -pl app spring-boot:run

# Test endpoint
curl http://localhost:8080/planner/day-plan
```

---

## 📁 Full Project Structure

```
mealcraft-ddd-clean-architecture/
├── pom.xml                              # Parent POM
├── app/                                 # Spring Boot application
│   └── src/main/java/com/mealcraft/
│       ├── MealCraftApplication.java
│       └── config/PlannerConfig.java    # Wiring
└── modules/
    └── planner/                         # MODULAR MONOLITH
        ├── planner-domain/              # CLEAN ARCH: Domain
        │   └── DayPlan, Meal, Macros... # DDD: Aggregates, Value Objects
        ├── planner-application/         # CLEAN ARCH: Use Cases
        │   ├── usecase/GetDayPlan.java
        │   └── port/DayPlanProvider.java
        ├── planner-infra/               # CLEAN ARCH: Adapters
        │   └── InMemoryDayPlanProvider.java
        └── planner-api/                 # CLEAN ARCH: Controllers
            └── PlannerController.java
```

---

## 📚 Learning Resources

- [Clean Architecture by Uncle Bob](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Modular Monolith with DDD](https://github.com/kgrzybek/modular-monolith-with-ddd)
- [Domain-Driven Design Quickly](https://www.infoq.com/minibooks/domain-driven-design-quickly/)
