# Lambda-Based Visitor Implementation

This document explains the lambda-based visitor implementation added to the Boolean Formula project, as described in MIT 6.031 Reading 28.

## What Was Added

### 1. `Formula.makeVisitor()` Factory Method

Located in `Formula.java`, this static method creates visitor instances from lambda expressions:

```java
public static <R> Visitor<R> makeVisitor(
        Function<Variable, R> onVariable,
        Function<Not, R> onNot,
        Function<And, R> onAnd,
        Function<Or, R> onOr) {
    return new Visitor<R>() {
        public R on(Variable var) { return onVariable.apply(var); }
        public R on(Not not) { return onNot.apply(not); }
        public R on(And and) { return onAnd.apply(and); }
        public R on(Or or) { return onOr.apply(or); }
    };
}
```

This factory method allows you to create visitors inline using lambda expressions, without needing to create a separate visitor class.

### 2. `FormulaUtils.evaluate()` - Lambda-Based Evaluation

Located in `FormulaUtils.java`, this demonstrates how to use `makeVisitor()` for a complete recursive operation:

```java
public static boolean evaluate(Formula formula, Map<String, Boolean> map) {
    return formula.accept(Formula.makeVisitor(
        (Variable var) -> map.get(var.name()),
        (Not not) -> !evaluate(not.formula(), map),
        (And and) -> evaluate(and.left(), map) && evaluate(and.right(), map),
        (Or or) -> evaluate(or.left(), map) || evaluate(or.right(), map)
    ));
}
```

This is a more concise, functional programming style compared to creating a full visitor class.

## Comparison: Traditional vs Lambda-Based

### Traditional Visitor Approach

**Pros:**
- Explicit class with clear documentation
- Easy to add state (instance fields)
- Easier to debug with breakpoints
- Good for complex operations

**Example:**
```java
class EvaluateVisitor implements Formula.Visitor<Boolean> {
    private final Map<String, Boolean> map;
    
    public EvaluateVisitor(Map<String, Boolean> map) {
        this.map = map;
    }
    
    @Override public Boolean on(Variable var) {
        return map.get(var.name());
    }
    
    @Override public Boolean on(Not not) {
        return !not.formula().accept(this);
    }
    
    // ... more methods
}

// Usage
boolean result = formula.accept(new EvaluateVisitor(map));
```

### Lambda-Based Visitor Approach

**Pros:**
- More concise code
- Functional programming style
- Resembles pattern matching
- Good for simple, one-off operations
- Code for all cases is co-located

**Example:**
```java
boolean result = FormulaUtils.evaluate(formula, map);

// Or inline:
boolean result = formula.accept(Formula.makeVisitor(
    var -> map.get(var.name()),
    not -> !evaluate(not.formula(), map),
    and -> evaluate(and.left(), map) && evaluate(and.right(), map),
    or -> evaluate(or.left(), map) || evaluate(or.right(), map)
));
```

## When to Use Each Approach

### Use Traditional Visitor When:
- The operation is complex and needs documentation
- You need to maintain state across recursive calls
- You want clear debugging with named methods
- The visitor will be reused in multiple places
- You need clear separation of concerns

### Use Lambda-Based Visitor When:
- The operation is simple and clear from the code
- It's a one-off operation for a specific context
- You want concise, functional-style code
- The operation closely resembles pattern matching
- All cases can be expressed concisely

## Project Changes Summary

1. **Package Structure**: Simplified from `edu.mit.ex28.formula` to just `formula`
2. **New Files Added**:
   - `FormulaUtils.java` - Contains lambda-based `evaluate()` method
3. **Modified Files**:
   - `Formula.java` - Added `makeVisitor()` factory method
   - `Main.java` - Added examples of both approaches
   - `FormulaTest.java` - Added 7 new tests for lambda-based evaluation (total: 27 tests)
4. **Test Results**: All 27 tests pass ✓

## Examples from Main.java

The `Main.java` file now demonstrates three approaches:

1. **Traditional Visitor**: Using `EvaluateVisitor` class
2. **Lambda via Utility**: Using `FormulaUtils.evaluate()`
3. **Direct makeVisitor**: Creating visitors inline

All three approaches produce the same results but offer different trade-offs in terms of verbosity, reusability, and readability.
