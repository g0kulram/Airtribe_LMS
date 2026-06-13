---

### Design_Notes.md

```markdown
# LearnTrack: Architecture & Design Decisions

This document outlines the core structural architectural decisions, design choices, and clean code practices used throughout the development of the LearnTrack system[cite: 86].

---

## 🏗️ Architectural Layout
The system implements a classic **Layered Architecture Pattern** to achieve clean separation of concerns:
* **UI Layer (`Main.java`):** Manages user interactions, text rendering, and simple input collection[cite: 9, 70, 85].
* **Business Logic Layer (`service/`):** Manages semantic operations, checks for business constraints, and orchestrates workflows[cite: 23, 69].
* **Data Layer (`repository/`):** Acts as an isolated data gateway, handling mutations and reads against the storage layer[cite: 17].

---

## 💾 Core Decisions & Technical Breakdowns

### 1. In-Memory Collection Strategy (`ArrayList` Usage)
To satisfy the baseline requirement of building an accessible, lightweight application without an external database, standard Java `ArrayList` collections are used to store data[cite: 49, 82]:
* **Why `ArrayList`?** It provides fast, $O(1)$ constant-time random access reads, which perfectly suits console menu workflows where items are frequently listed or scanned sequentially.
* **Defensive Copying:** To safeguard data integrity, the repository layer's `findAll()` methods return a new shallow-copy `ArrayList` instance rather than an original internal reference[cite: 58]. This prevents the UI or outside services from accidentally modifying the source records outside of official repository channels.

### 2. Static Members & IdGenerator Strategy
Predictable identifiers are critical for managing business relationships. The `IdGenerator` utility utilizes static state members to manage this safely[cite: 79, 80]:
* **Tracking State:** High-level primitive integer counters (`studentCounter`, `courseCounter`, `enrollmentCounter`) are defined using the `static` keyword. This keeps their state anchored directly to the class lifecycle rather than individual instances, guaranteeing sequential incrementation.
* **Encapsulation:** The utility class defines a private, empty constructor to completely block outside instantiation. This makes its role as a pure, stateless generator explicit.

### 3. Object-Oriented Modeling (Inheritance decisions)
To model systemic users accurately, a **`Person` $\rightarrow$ `Student`** structural class hierarchy was chosen[cite: 78]:
* **`Person` (Base Class):** Encapsulates cross-cutting human characteristics (`id`, `name`, `email`) and exposes a base polymorphically ready `getDetails()` method[cite: 54, 75].
* **`Student` (Sub-Class):** Inherits core parameters from `Person` via `super(...)` and extends specialization fields like `department`[cite: 78].
* **Polymorphism:** `Student` overrides `getDetails()`. Calling this method at runtime dynamically resolves to print both common personal fields and student-specific major departments seamlessly.

---

## ✨ Clean Code Practices Applied

* **Input Validation & Fail-Fast Mechanics:** The `InputValidator` checks arguments immediately at the start of service methods before executing any logic. This prevents bad data from corrupting the system early on.
* **Custom Checked Exceptions:** Instead of using generic runtime exceptions, custom business-specific errors (like `EntityNotFoundException`) are explicitly thrown[cite: 85]. This enforces compile-time safety and forces the calling UI layer to handle missing entities gracefully[cite: 85].
* **Scanner Protection:** To prevent the application from throwing uncaught `InputMismatchException` crashes when users enter non-numeric text into menus, the input system reads choices as raw strings and parses them safely via `Integer.parseInt()`.
* **Descriptive Naming:** Classes, methods, and variables follow standardized Java camelCase naming conventions to maximize readability for any developer reviewing the project.