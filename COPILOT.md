# COPILOT.md — MealCraft Session Context

> **IMPORTANT**: When the user asks "what's next?", check the NEXT STEP section below, guide them through it, then update this file with the new next step.

---

## 🎯 Current Status

| Item | Status |
|------|--------|
| Root pom.xml | ✅ Done |
| planner-domain | ✅ Done |
| planner-application | ✅ Done |
| planner-infra | ✅ Done |
| planner-api | ✅ Done |
| app module | ✅ Done |
| Compile | ✅ Passes |
| Run & Test endpoint | ⏳ Pending |

---

## 📋 NEXT STEP

### Step: Verify the application runs and endpoint works

**Goal**: Start the app and test `GET /planner/day-plan`

**Commands to run**:
```bash
# Start the application
./mvnw -pl app spring-boot:run

# In another terminal, test the endpoint
curl http://localhost:8080/planner/day-plan | jq
```

**Expected**: JSON response with `nutritional_plan` and `daily_meals` array.

**After success**: Update this file to mark "Run & Test endpoint" as ✅ Done, then set next step to "Add unit tests".

---

## 🗺️ Roadmap (Future Iterations)

| # | Step | Description |
|---|------|-------------|
| 1 | ✅ | Basic planner module with hardcoded day plan |
| 2 | ⏳ | Verify app runs and endpoint returns JSON |
| 3 | ⬜ | Add unit tests for domain and use case |
| 4 | ⬜ | Add validation to domain (e.g., calories > 0) |
| 5 | ⬜ | Create `recipes` module (second bounded context) |
| 6 | ⬜ | Add persistence (H2 or PostgreSQL) |
| 7 | ⬜ | Add OpenAPI/Swagger documentation |
| 8 | ⬜ | Add error handling (domain exceptions) |
| 9 | ⬜ | Create `profiles` module for user preferences |
| 10 | ⬜ | Inter-module communication (planner uses recipes) |

---

## 🏛️ Architecture Reference

### Module Structure (Modular Monolith)
```
modules/
└── planner/              ← Bounded Context
    ├── planner-domain/      ← Pure domain (DDD)
    ├── planner-application/ ← Use cases + ports
    ├── planner-infra/       ← Adapters
    └── planner-api/         ← REST layer
```

### Dependency Direction (Clean Architecture)
```
api ───┐
       ├──▶ application ──▶ domain
infra ─┘
```

### DDD Patterns Used
- **Aggregate Root**: `DayPlan`
- **Value Objects**: `Macros`, `NutritionalPlan`
- **Entities**: `Meal`, `FoodItem`
- **Ports**: `DayPlanProvider` (interface)
- **Use Case**: `GetDayPlan`

---

## 📝 Session Notes

- Java 21, Spring Boot 3.2.2
- Using records for immutability
- `@JsonProperty` for snake_case JSON output
- No database yet (in-memory hardcoded data)
