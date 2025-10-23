# Family Tree OOP Project - README

## Brief Description

This is an in-memory Family Tree application that models people and their relationships with comprehensive query capabilities. The application supports creating persons, establishing parent-child relationships, managing marriages, and querying family relationships including ancestors, descendants, siblings, and spouses.

## Features

- **Person Management**: Create persons with attributes (name, gender, birth/death years)
- **Relationship Management**:
    - Parent-child relationships (max 2 parents per child)
    - Marriage relationships with year tracking
    - Divorce support
- **Family Queries**:
    - Ancestors traversal with generation depth control
    - Descendants traversal
    - Siblings identification
    - Children and spouse queries
- **Validation**: Comprehensive input validation and cycle prevention
- **CLI Interface**: Interactive command-line interface

## OOP Concepts and Design Patterns

### OOP Concepts Applied:

1. **Encapsulation**: All fields are private with controlled access through getters/setters
2. **Inheritance**: Abstract `Person` class with `Adult` and `Minor` subclasses
3. **Polymorphism**: Runtime polymorphism through method overriding in subclasses
4. **Abstraction**: Interfaces define contracts without implementation details
5. **Composition**: FamilyTree composes Person objects and relationship managers

### Design Patterns:

#### 1. Composite Pattern (Required)
- **Applied in**: `Person` class hierarchy
- **Components**:
    - `Person` acts as the Component
    - `Adult` and `Minor` are Concrete Components
    - Composite structure enables tree traversal for ancestors/descendants
- **Usage**: Uniform treatment of individual persons and family tree structures

#### 2. Factory Method Pattern
- **Applied in**: `PersonFactory` class
- **Implementation**: Centralized creation of Person objects with automatic ID generation
- **Benefits**: Encapsulates object creation logic, supports future extensibility

#### 3. Strategy Pattern
- **Applied in**: `TraversalStrategy` interface with implementations
- **Implementations**: `DFSTraversal` and `BFSTraversal` classes
- **Usage**: Pluggable algorithms for tree traversal

#### 4. Visitor Pattern
- **Applied in**: `PersonVisitor` interface
- **Usage**: Enables operations on Person objects without modifying their classes

## UML Class Diagram Description

### Classes and Interfaces:

**Core Model:**
- `Person` (abstract): Base class with id, name, gender, birth/death years
- `Adult extends Person`: Specialized person type
- `Minor extends Person`: Specialized person type with age-based rules
- `FamilyTree`: Main registry managing all persons and relationships

**Pattern Implementations:**
- `PersonFactory`: Factory for creating Person objects
- `TraversalStrategy` (interface): Defines traversal contract
- `DFSTraversal implements TraversalStrategy`: Depth-first search implementation
- `Renderer` (interface): Defines rendering contract
- `IndentedTreeRenderer implements Renderer`: Tree-style output formatter
- `PersonVisitor` (interface): Visitor pattern for Person operations

**Supporting Classes:**
- `Gender` (enum): Gender enumeration
- `FamilyTreeCLI`: Command-line interface handler

### Key Relationships:

1. **Inheritance**:
    - `Adult` → `Person`
    - `Minor` → `Person`

2. **Realization**:
    - `DFSTraversal` → `TraversalStrategy`
    - `IndentedTreeRenderer` → `Renderer`

3. **Associations**:
    - `FamilyTree` 1..* → `Person` (aggregation)
    - `Person` 0..2 → `Person` (parents association)
    - `Person` 0..* → `Person` (children association)
    - `Person` 0..1 → `Person` (spouse association)

4. **Dependencies**:
    - `FamilyTreeCLI` depends on `FamilyTree`
    - `PersonFactory` creates `Person` objects

### Key Methods:
- `Person`: addChild(), addParent(), setSpouse(), isAlive(), ageIn()
- `FamilyTree`: addPerson(), addParentChild(), marry(), ancestorsOf(), descendantsOf()
- `TraversalStrategy`: traverse()
- `Renderer`: render(), renderFamilyTree()

## How to Run the Program

### Prerequisites:
- Java 17 or higher
- Standard Java environment

### Execution:
```bash
javac *.java
java FamilyTreeCLI

```

## Available Commands

### ADD_PERSON
**Syntax:** `ADD_PERSON "Full Name" GENDER birthYear [deathYear]`  
**Description:** Adds a new person to the family tree  
**Example:** `ADD_PERSON "John Smith" MALE 1980`  
**Example with death year:** `ADD_PERSON "Jane Doe" FEMALE 1950 2020`

### ADD_PARENT_CHILD
**Syntax:** `ADD_PARENT_CHILD parentId childId`  
**Description:** Establishes a parent-child relationship between two persons  
**Example:** `ADD_PARENT_CHILD P001 P002`

### MARRY
**Syntax:** `MARRY personAId personBId year`  
**Description:** Records a marriage between two persons with the specified year  
**Example:** `MARRY P001 P002 2010`

### ANCESTORS
**Syntax:** `ANCESTORS personId generations`  
**Description:** Displays the ancestors of a person up to the specified number of generations  
**Example:** `ANCESTORS P003 2`

### DESCENDANTS
**Syntax:** `DESCENDANTS personId generations`  
**Description:** Displays the descendants of a person up to the specified number of generations  
**Example:** `DESCENDANTS P001 3`

### SIBLINGS
**Syntax:** `SIBLINGS personId`  
**Description:** Lists all siblings of a person (share at least one parent)  
**Example:** `SIBLINGS P003`

### SHOW
**Syntax:** `SHOW personId`  
**Description:** Displays a detailed summary of a person's information  
**Example:** `SHOW P001`

### LIST
**Syntax:** `LIST`  
**Description:** Shows all people currently in the family tree

### HELP
**Syntax:** `HELP`  
**Description:** Displays all available commands and their usage

### EXIT
**Syntax:** `EXIT`  
**Description:** Quits the Family Tree application

## SAMPLE OUTPUT
> ADD_PERSON "Aizada Toktobekova" FEMALE 1975
-> P001

> ADD_PERSON "Nurlan Shaidullaev" MALE 1983
-> P002

> ADD_PERSON "Aman Shaidullaev" MALE 2010
-> P003

> MARRY P001 P002 2009
OK

> ADD_PARENT_CHILD P001 P003
OK

> ADD_PARENT_CHILD P002 P003
OK

> ANCESTORS P003 2
- P003 Aman Shaidullaev (MALE, b.2010)
    - P001 Aizada Toktobekova (FEMALE, b.1975)
    - P002 Nurlan Shaidullaev (MALE, b.1983)

> DESCENDANTS P001 1
- P001 Aizada Toktobekova (FEMALE, b.1975)
    - P003 Aman Shaidullaev (MALE, b.2010)

> SIBLINGS P003
<none>

> SHOW P001
P001 | Aizada Toktobekova | FEMALE | b.1975 | spouse=P002 | children=1




## Error Handling

The application provides clear error messages for:

- **Invalid commands or syntax**
- **Unknown person IDs**
- **Relationship cycles**
- **Exceeding maximum parents (2)**
- **Invalid years (death before birth)**
- **Marriage constraints**

## Design Pattern Identification in UML

In the UML diagram, the patterns are visually represented:

**Composite Pattern**: Shown by the recursive association of `Person` with itself (parent-child relationships)

**Factory Method Pattern**: Represented by `PersonFactory` class with creation methods and dependency relationships to `Person` subclasses

**Strategy Pattern**: Shown through `TraversalStrategy` interface realization by concrete strategy classes

**Visitor Pattern**: Represented by `PersonVisitor` interface with visit methods for each Person type

The UML clearly shows the separation of concerns and how each pattern contributes to the overall architecture's flexibility and maintainability.