# Builder Design Pattern

## Why Use the Builder Pattern?
The Builder pattern is used to construct complex objects step by step. It separates the construction of an object from its representation, allowing the same construction process to create different representations. This is especially useful when an object requires many parameters or configuration steps, and you want to avoid a telescoping constructor or inconsistent state.

## How Does the Builder Pattern Work?
- Define a `Builder` abstract class/interface with methods for configuring parts of the product.
- Implement concrete builder classes for specific product variants.
- Use a `Director` class to orchestrate the building process, calling builder methods in a specific order.
- The product class is built incrementally by the builder.

## Where Is the Builder Pattern Used?
- When creating objects with many optional or mandatory parameters.
- When the construction process must allow different representations (e.g., different configurations of a desktop computer).
- In frameworks and libraries for building UI components, queries, or configuration objects.

---

## UML Diagram (Mermaid)
```mermaid
classDiagram
    class Desktop {
        -String graphicsCard
        -String memory
        -String motherboard
        -String monitor
        -String storage
        -String processor
        +display()
        +getGraphicsCard()
        +setGraphicsCard()
        +getMotherBoard()
        +setMotherboard()
        +getMonitor()
        +setMonitor()
        +getMemory()
        +setMemory()
        +getStorage()
        +setStorage()
        +getProcessor()
        +setProcessor()
    }

    class DesktopBuilder {
        #Desktop desktop
        +buildGraphicsCard()
        +buildMotherboard()
        +buildMonitor()
        +buildMemory()
        +buildStorage()
        +buildProcessor()
        +getDesktop()
    }

    class DellDesktopBuilder {
        +buildGraphicsCard()
        +buildMotherboard()
        +buildMonitor()
        +buildMemory()
        +buildStorage()
        +buildProcessor()
    }

    class HPDesktopBuilder {
        +buildGraphicsCard()
        +buildMotherboard()
        +buildMonitor()
        +buildMemory()
        +buildStorage()
        +buildProcessor()
    }

    class DesktopDirector {
        +build()
    }

    DesktopBuilder <.. DellDesktopBuilder
    DesktopBuilder <.. HPDesktopBuilder
    DesktopBuilder <-- DesktopDirector
    Desktop --o DesktopBuilder 
```
Reference: See `DesktopBuilderDemo.java` for full code.

---

## Pros and Cons
**Pros:**
- Simplifies the creation of complex objects.
- Improves code readability and maintainability.
- Allows step-by-step construction and validation.
- Supports different representations of the product.
- Avoids large constructors with many parameters.

**Cons:**
- Adds extra classes and complexity to the codebase.
- May be overkill for simple objects.
- Can make code harder to follow if overused.