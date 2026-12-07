# CS-665 Class Project - Computer Configuration Shop

Name: Jiankai Wang
Course: CS-665 Software Designs & Patterns
Date: 12/06/2026

## Scenario

The program is a console-based shop for custom computers. A customer either
selects a price tier or assembles a configuration step by step, adds an
overclock upgrade, and subscribes to a part price. The shop keeps one price
catalog, and each configuration keeps the prices that were current when its
parts were added.

## Patterns

### Factory Method

- `ComputerFactory` is the abstract creator and declares `createComputer()`.
- `BudgetComputerFactory` and `GamingComputerFactory` are concrete creators.
  Each selects its own part list and assembles it through `ComputerBuilder`.
- The client calls `createComputer()` on the abstract type, so the tier recipe
  stays inside the subclass.

### Builder (new pattern)

`ComputerBuilder` assembles a configuration in steps:

`withCpu()` -> `withMotherboard()` -> `withRam()` -> `withStorage()` ->
`withGpu()` -> `withPsu()` -> `build()`

Each `withX()` method reads the current part price from `PriceCatalog` and
locks it into the configuration being assembled. `build()` performs three
checks:

1. all required parts are present;
2. the CPU socket equals the motherboard socket;
3. the total power draw does not exceed the PSU rating.

The pattern has no Director. The concrete factory acts as the director: it
knows the tier recipe and calls the builder directly. This removes one
indirection layer and keeps the class count inside the UML limit.

### Decorator

- `Computer` is the component and also the concrete base configuration.
- `ComputerDecorator` is the abstract decorator. It extends `Computer` (is-a)
  and holds the wrapped `Computer` (has-a).
- `OverclockUpgrade` is the concrete decorator. It adds 45 W and $120.

The decorator constructor checks the power budget before the upgrade is
created:

```
wrapped.getPowerDraw() + extraPower <= wrapped.getPsuWattage()
```

If the check fails, the constructor throws `IllegalStateException`.

### Observer

- `PriceCatalog` is the subject and the single price source.
- `PriceObserver` is the observer interface.
- `Customer` is the concrete observer. It is described in the class-model
  section because it is not drawn in the UML diagram.

`subscribe(observer, partId, targetPrice)` stores a `Subscription`.
`updatePrice()` notifies an observer only when the updated price is at or
below the target price. A price above the target produces no notification.

## Business rules

1. **Socket compatibility (Builder).** `build()` compares `cpu.socket()` with
   `motherboard.socket()` and throws `IllegalStateException` when they differ.
2. **Power budget (Decorator).** `ComputerDecorator` rejects an upgrade whose
   added power would push the total above the PSU rating.
3. **Target-price subscription (Observer).** `PriceCatalog` filters
   notifications by the target price stored in `Subscription`.

## Testing

Eight JUnit 4 tests in four classes:

| Test class | Test | What it verifies |
|---|---|---|
| `ComputerBuilderTest` | `testBuildWithMatchingSocket` | Assembly succeeds: 650 W PSU, 151 W total, $565.00 (435 parts + 130 fixed fee) |
| `ComputerBuilderTest` | `testMismatchedSocketThrows` | Rule 1: LGA1700 CPU on an AM5 board is rejected |
| `ComputerBuilderTest` | `testMissingRequiredPartThrows` | A configuration without storage cannot be built |
| `ComputerDecoratorTest` | `testOverclockUpgradeAddsPriceAndPower` | The decorator adds $120 and 45 W and keeps the wrapped PSU rating |
| `ComputerDecoratorTest` | `testPowerLimitExceededThrows` | Rule 2: 136 W build on a 150 W PSU is accepted, then 181 W after the upgrade is rejected |
| `PriceCatalogTest` | `testNotifiesWhenPriceReachesTarget` | Rule 3: a price at or below the target notifies once |
| `PriceCatalogTest` | `testDoesNotNotifyAboveTarget` | Rule 3: a price above the target produces no notification |
| `ComputerFactoryTest` | `testDifferentTiersProduceDifferentComputers` | Factory Method: the two tiers differ in parts, price, and power draw |

`Main` runs the same paths as a standalone program, including the two
exception cases and the price alert.

## Class model

The UML class diagram (`CS665_UML_Class_Diagram.pdf`) contains eight classes:

| Class | Pattern role |
|---|---|
| `Computer` | Component and concrete component (Decorator) |
| `ComputerDecorator` | Abstract decorator |
| `OverclockUpgrade` | Concrete decorator |
| `ComputerBuilder` | Builder |
| `ComputerFactory` | Abstract creator (Factory Method) |
| `BudgetComputerFactory` | Concrete creator (representative tier) |
| `PriceCatalog` | Subject and price source (Observer) |
| `PriceObserver` | Observer interface |

The following types are part of the implementation but are not drawn in the
diagram:

- `Customer`: concrete observer. It is omitted to keep the diagram within the
  required 5-8 classes. It only logs the notification.
- `Cpu`, `Motherboard`, `Ram`, `Storage`, `Gpu`: immutable records that carry
  part data (identifier, socket or capacity, power draw). They are data types,
  not pattern roles.
- `Subscription`: internal record that stores observer, part identifier, and
  target price.
- `GamingComputerFactory`: second concrete factory. The diagram shows
  `BudgetComputerFactory` as the representative of the two tiers.

## Design discussion

### Flexibility

- A new upgrade is one subclass of `ComputerDecorator`.
- A new price tier is one subclass of `ComputerFactory`.
- A new observer is one implementation of `PriceObserver`.

These additions do not require changes to any existing class.

A new part type is different: it needs one record in `model/parts`, one
`withX()` method on `ComputerBuilder`, and the price and power calculation in
`Computer` has to include it.

### Simplicity and readability

The code is split by role: `model`, `model/parts`, `builder`, `factory`,
`observer`. Each class has one responsibility, and `build()` validation is
three explicit checks rather than a configuration framework. The demo in
`Main` follows the same order as the presentation: factory, builder,
decorator, observer.

### Avoiding duplicated code

- The total power is computed once in `Computer.getPowerDraw()`.
- `ComputerBuilder.build()` creates a candidate `Computer` and compares its
  computed power with `getPsuWattage()`, so the power formula is not repeated.
- `ComputerDecorator` delegates price, description, power, and PSU rating to
  the wrapped object; each concrete decorator overrides only the values it
  changes.
- Part prices are read and locked in the builder's `withX()` methods, not in
  the factories or in `Computer`.

### Pattern selection

- **Factory Method** is used because two tiers share one creation interface
  but use different part lists.
- **Builder** is the new pattern for this project. A configuration has many
  steps and cross-part validation, which would otherwise produce a long
  constructor or a mutable setup object.
- **Decorator** is used because upgrades combine. A subclass per combination
  (overclock, memory, cooling, warranty) would grow exponentially; one
  decorator chain handles the combinations.
- **Observer** is used because the customer reacts to price events rather than
  polling the catalog. The subject-side target-price filter keeps `Customer`
  free of business rules.

### Design trade-offs

- `Computer` is a concrete class, and `ComputerDecorator` extends it and holds
  it. Component and concrete component are merged to stay within the 5-8 class
  limit. The cost is that a decorator inherits fields it does not use (a small
  information-hiding trade-off). Splitting them would add `BasicComputer` as a
  ninth class.
- `ComputerFactory` passes `PriceCatalog` to the builder and does not query
  prices itself. Price reads happen only in `ComputerBuilder`.
- Prices are read and locked when a part is added to the builder, not when
  `build()` runs. A later price change affects parts added afterwards and
  triggers observer notifications, but not a part that is already in a
  configuration.
- `Computer` has a public constructor, so a caller could create an instance
  without `ComputerBuilder` and skip the socket and power checks. Only
  `ComputerBuilder` calls this constructor today, and the builder is the
  intended entry point. Making the constructor package-private would require
  moving `ComputerBuilder` into `model`, which would drop the separate
  `builder` package used to describe the pattern.

## Build and run

Requirements: Java 25 JDK and Maven 3.86 or newer. Check both tools:

```bash
java -version
mvn -version
```

Compile, test, and run:

```bash
mvn clean compile
mvn clean test
mvn exec:java
```

Generate the Checkstyle report and inspect `target/site/checkstyle.html`:

```bash
mvn checkstyle:checkstyle
```

Generate the JaCoCo coverage report (optional):

```bash
mvn clean verify
```

The UML source is `CS665_UML_Class_Diagram.puml`; the submitted diagram is
`CS665_UML_Class_Diagram.pdf`.
