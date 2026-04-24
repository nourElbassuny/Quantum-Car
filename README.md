# Quantum Car Factory

This project is a simple OOP implementation of a car factory where cars can be created with different engine types and engines can be replaced at runtime.

The implementation is intentionally focused on **design patterns** and clean separation of responsibilities.

## Design Patterns Used

### 1) Strategy Pattern
The engine behavior is modeled as a strategy so `Car` can work with any engine implementation without changing car logic.

- Strategy interface: `EngineStrategy`
- Concrete strategies:
  - `GasolineEngine`
  - `ElectronicEngine`
  - `MixedHybridEngine`
- Strategy context: `Car`

How it helps:
- Engine is replaceable at runtime.
- `Car` delegates engine-speed synchronization to the installed strategy via `syncWithCarSpeed(int)`.
- Different engine algorithms are encapsulated behind one contract.

### 2) Factory Pattern (Simple Factory / Factory Method style)
`CarFactory` centralizes object creation and engine replacement.

- `createCar(EngineType, String)` creates a ready car with the selected engine.
- `replaceEngine(Car, EngineType)` swaps the engine for an existing car.
- `EngineType` enum defines available types: `GASOLINE`, `ELECTRONIC`, `MIXED_HYBRID`.

How it helps:
- Client code does not directly instantiate concrete engine classes.
- Creation logic stays in one place and is easy to extend.

### 3) Builder Pattern
`CarBuilder` builds `Car` instances in a readable way.

- `withName(String)`
- `withEngine(EngineStrategy)`
- `build()`

How it helps:
- Keeps car construction explicit and flexible.
- Avoids telescoping constructors as the model grows.

## Hybrid Engine Design

`MixedHybridEngine` contains both:
- `GasolineEngine`
- `ElectronicEngine`

Switching rule:
- Below `50 km/h`: use `ElectronicEngine`
- `50 km/h` and above: use `GasolineEngine`

Cost optimization:
- The inactive engine is always reduced to `0`, so both engines do not run simultaneously.

## Project Structure

- `Main.java`: Demonstration and testing for all car types + engine replacement
- `Car.java`: Car behavior (`start`, `stop`, `accelerate`, `brake`)
- `EngineStrategy.java`: Strategy contract
- `GasolineEngine.java`, `ElectronicEngine.java`, `MixedHybridEngine.java`: Engine strategies
- `CarFactory.java`, `EngineType.java`: Factory layer
- `CarBuilder.java`: Builder layer

## Behavior Summary

- Car operations:
  - `start`: starts at speed `0`
  - `stop`: brakes to `0` then stops
  - `accelerate`: `+20 km/h` up to `200 km/h`
  - `brake`: `-20 km/h` down to `0`
- Engine operations:
  - `increase`: `+1 km/h`
  - `decrease`: `-1 km/h` (not below `0`)
- Car always notifies/synchronizes engine speed on every speed change.

## Run

From project root:

```bash
javac src/*.java
java -cp src Main
```

On Windows PowerShell:

```powershell
javac src\*.java
java -cp src Main
```
