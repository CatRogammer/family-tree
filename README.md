# README.md

## Family Tree Application

This is an in-memory family tree application implemented in Java 17+. It models people and relationships, supports queries for ancestors, descendants, siblings, and marriages, and demonstrates OOP principles including encapsulation, inheritance, polymorphism, abstraction, and access modifiers. It uses interfaces/abstract classes and composition effectively.

The application is a console/CLI app with no GUI or external libraries. All data is stored in memory using Java collections. Input validation and error handling are implemented, throwing `IllegalArgumentException` for invalid operations (e.g., cycles, more than 2 parents, active marriages).

## Features

- **Core Model**: Person with encapsulated fields (id, fullName, gender, birthYear, deathYear). Computed methods for `isAlive()` and `ageIn(year)`.
- **Relationships**: Parent-child (max 2 parents, cycle prevention), spouse (one active, with marriage/divorce years).
- **Queries**: Ancestors, descendants (indented tree), siblings, show summary.
- **CLI Commands**: As specified, with parsing for quoted names and optional fields.

## OOP Concepts Used

- **Encapsulation**: All fields are private with controlled getters/setters and validation (e.g., birthYear <= deathYear).
- **Inheritance**: Demonstrated in `TraversalStrategy` hierarchy where `RecursionTraversal` and `FlatTraversal` extend the abstract class `TraversalStrategy`.
- **Polymorphism**: Runtime polymorphism via `TraversalStrategy` references (e.g., `TraversalStrategy strategy = new RecursionTraversal();` for indented printing, could switch to `FlatTraversal` for flat list).
- **Abstraction**: Abstract class `TraversalStrategy` hides implementation details of traversal.
- **Access Modifiers**: Private fields, package-private methods for internal mutations, public APIs for queries.
- **Interfaces/Abstract Classes & Composition**: Abstract class for strategies; composition in `Person` (composes `Marriage`, children/parents collections) and `FamilyTree` (composes map of `Person`).

## Design Patterns Used

- **Composite (required)**: Applied to `Person` class. Each `Person` acts as a component that can be a leaf (no children) or composite (has children). This enables uniform recursive operations like printing descendant subtrees. See `Person` class with `children` list and recursive print methods in `TraversalStrategy` implementations.
- **Builder**: `PersonBuilder` for fluent, validated construction of `Person` objects with optional fields. Used in `FamilyTree.addPerson()`.
- **Strategy**: `TraversalStrategy` abstract class with concrete implementations (`RecursionTraversal` for indented tree, `FlatTraversal` for flat list). Maps to `TraversalStrategy` (abstract class) and its subclasses. Used in `FamilyTree` for pluggable printing of ancestors/descendants.

(Note: I implemented three patterns for robustness, but Composite and Strategy/Builder satisfy the requirement.)

## How to Run

1. Compile: `javac *.java` (all classes in one package).
2. Run: `java Cli`.
3. Enter commands at the `> ` prompt. Use `EXIT` to quit.
4. Example session as provided in the problem statement.

## Sample Outputs

For the example session:
- `ADD_PERSON "Aizada Toktobekova" FEMALE 1975` → `P001`
- `ADD_PERSON "Nurlan Shaidullaev" MALE 1983` → `P002`
- `ADD_PERSON "Aman Shaidullaev" MALE 2010` → `P003`
- `MARRY P001 P002 2009` → `OK`
- `ADD_PARENT_CHILD P001 P003` → `OK`
- `ADD_PARENT_CHILD P002 P003` → `OK`
- `ANCESTORS P003 2` → Indented tree as shown.
- `SIBLINGS P003` → `<none>`
- `SHOW P001` → `P001 | Aizada Toktobekova | FEMALE | b.1975 | spouse=P002 | children=1`

## Edge Cases Handled

- Adding third parent: Rejected.
- Cycle attempts: Detected and rejected via reachability check.
- Marrying with active marriage: Rejected.
- Invalid years: Rejected.
- Unknown IDs: Rejected with message.

(Unit tests not included but recommended for production; core logic like cycle prevention can be tested via JUnit.)