# Boolean Formula with Visitor Pattern

This project implements the Boolean formula recursive data type using the Visitor pattern, as described in MIT 6.031 Reading 28: Little Languages II.

## Project Structure

```
Formula = Variable(name:String)
          + Not(formula:Formula)
          + And(left:Formula, right:Formula)
          + Or(left:Formula, right:Formula)
```

## Features

- **Recursive ADT**: Boolean formulas represented as an immutable recursive data type
- **Visitor Pattern**: Operations implemented using the Visitor pattern for type-safe, extensible operations
- **Two Visitor Implementations**:
  - `VariablesInFormula`: Extracts all variable names from a formula
  - `EvaluateVisitor`: Evaluates a formula given variable assignments
- **Lambda-based Visitors**: `Formula.makeVisitor()` factory method enables concise functional-style visitors
- **Utility Methods**: `FormulaUtils.evaluate()` demonstrates lambda-based evaluation

## Building and Running

### Requirements
- Java 25
- Maven 3.6+

### Build
```bash
mvn clean compile
```

### Run Tests
```bash
mvn test
```

### Run Example

```bash
mvn exec:java -Dexec.mainClass="formula.Main"
```

## Example Usage

### Traditional Visitor Approach

```java
// Create formula: (P ∨ Q) ∧ ¬R
Formula f = new And(
    new Or(new Variable("P"), new Variable("Q")),
    new Not(new Variable("R"))
);

// Get all variables
Set<String> variables = f.accept(new VariablesInFormula());
// Result: {P, Q, R}

// Evaluate with specific values
Map<String, Boolean> assignment = Map.of("P", true, "Q", false, "R", false);
boolean result = f.accept(new EvaluateVisitor(assignment));
// Result: true
```

### Lambda-based Visitor Approach

```java
// Using the makeVisitor factory method with lambda expressions
Formula f = new And(new Variable("a"), new Not(new Variable("b")));
Map<String, Boolean> map = Map.of("a", true, "b", false);

// Concise functional style evaluation
boolean result = FormulaUtils.evaluate(f, map);
// Result: true

// Or use makeVisitor directly
boolean result2 = f.accept(Formula.makeVisitor(
    var -> map.get(var.name()),
    not -> !FormulaUtils.evaluate(not.formula(), map),
    and -> FormulaUtils.evaluate(and.left(), map) && FormulaUtils.evaluate(and.right(), map),
    or -> FormulaUtils.evaluate(or.left(), map) || FormulaUtils.evaluate(or.right(), map)
));
```

## Key Concepts from Reading 28

- **Visitor Pattern**: Allows adding new operations without modifying existing classes
- **makeVisitor Factory**: Enables concise lambda-based visitor creation for functional programming style
- **Double Dispatch**: Two method calls to achieve type-safe operation on variants
- **Static Type Safety**: No `instanceof` checks or unsafe casts needed
- **Ready for Change**: Easy to add new operations by creating new visitors

## References

- [MIT 6.031 Reading 28: Little Languages II](https://web.mit.edu/6.031/www/sp21/classes/28-little-languages-2/)
