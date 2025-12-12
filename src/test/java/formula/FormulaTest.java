package formula;

import org.junit.jupiter.api.Test;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for Boolean Formula and visitors.
 */
public class FormulaTest {

    @Test
    public void testVariableToString() {
        Formula var = new Variable("x");
        assertEquals("x", var.toString());
    }

    @Test
    public void testNotToString() {
        Formula not = new Not(new Variable("x"));
        assertEquals("¬x", not.toString());
    }

    @Test
    public void testAndToString() {
        Formula and = new And(new Variable("x"), new Variable("y"));
        assertEquals("(x ∧ y)", and.toString());
    }

    @Test
    public void testOrToString() {
        Formula or = new Or(new Variable("x"), new Variable("y"));
        assertEquals("(x ∨ y)", or.toString());
    }

    @Test
    public void testComplexFormulaToString() {
        // (P ∨ Q) ∧ ¬R
        Formula f = new And(
                new Or(new Variable("P"), new Variable("Q")),
                new Not(new Variable("R")));
        assertEquals("((P ∨ Q) ∧ ¬R)", f.toString());
    }

    @Test
    public void testVariablesInSingleVariable() {
        Formula var = new Variable("x");
        Set<String> vars = var.accept(new VariablesInFormula());
        assertEquals(Set.of("x"), vars);
    }

    @Test
    public void testVariablesInNot() {
        Formula not = new Not(new Variable("x"));
        Set<String> vars = not.accept(new VariablesInFormula());
        assertEquals(Set.of("x"), vars);
    }

    @Test
    public void testVariablesInAnd() {
        Formula and = new And(new Variable("x"), new Variable("y"));
        Set<String> vars = and.accept(new VariablesInFormula());
        assertEquals(Set.of("x", "y"), vars);
    }

    @Test
    public void testVariablesInOr() {
        Formula or = new Or(new Variable("x"), new Variable("y"));
        Set<String> vars = or.accept(new VariablesInFormula());
        assertEquals(Set.of("x", "y"), vars);
    }

    @Test
    public void testVariablesInComplexFormula() {
        // (P ∨ Q) ∧ ¬R
        Formula f = new And(
                new Or(new Variable("P"), new Variable("Q")),
                new Not(new Variable("R")));
        Set<String> vars = f.accept(new VariablesInFormula());
        assertEquals(Set.of("P", "Q", "R"), vars);
    }

    @Test
    public void testEvaluateVariable() {
        Formula var = new Variable("x");
        Map<String, Boolean> map = Map.of("x", true);
        boolean result = var.accept(new EvaluateVisitor(map));
        assertTrue(result);
    }

    @Test
    public void testEvaluateNotTrue() {
        Formula not = new Not(new Variable("x"));
        Map<String, Boolean> map = Map.of("x", true);
        boolean result = not.accept(new EvaluateVisitor(map));
        assertFalse(result);
    }

    @Test
    public void testEvaluateNotFalse() {
        Formula not = new Not(new Variable("x"));
        Map<String, Boolean> map = Map.of("x", false);
        boolean result = not.accept(new EvaluateVisitor(map));
        assertTrue(result);
    }

    @Test
    public void testEvaluateAndTrueTrue() {
        Formula and = new And(new Variable("x"), new Variable("y"));
        Map<String, Boolean> map = Map.of("x", true, "y", true);
        boolean result = and.accept(new EvaluateVisitor(map));
        assertTrue(result);
    }

    @Test
    public void testEvaluateAndTrueFalse() {
        Formula and = new And(new Variable("x"), new Variable("y"));
        Map<String, Boolean> map = Map.of("x", true, "y", false);
        boolean result = and.accept(new EvaluateVisitor(map));
        assertFalse(result);
    }

    @Test
    public void testEvaluateOrTrueFalse() {
        Formula or = new Or(new Variable("x"), new Variable("y"));
        Map<String, Boolean> map = Map.of("x", true, "y", false);
        boolean result = or.accept(new EvaluateVisitor(map));
        assertTrue(result);
    }

    @Test
    public void testEvaluateOrFalseFalse() {
        Formula or = new Or(new Variable("x"), new Variable("y"));
        Map<String, Boolean> map = Map.of("x", false, "y", false);
        boolean result = or.accept(new EvaluateVisitor(map));
        assertFalse(result);
    }

    @Test
    public void testEvaluateComplexFormula() {
        // (P ∨ Q) ∧ ¬R with P=true, Q=false, R=false
        Formula f = new And(
                new Or(new Variable("P"), new Variable("Q")),
                new Not(new Variable("R")));
        Map<String, Boolean> map = Map.of("P", true, "Q", false, "R", false);
        boolean result = f.accept(new EvaluateVisitor(map));
        assertTrue(result);
    }

    @Test
    public void testEvaluateComplexFormulaFalse() {
        // (P ∨ Q) ∧ ¬R with P=false, Q=false, R=true
        Formula f = new And(
                new Or(new Variable("P"), new Variable("Q")),
                new Not(new Variable("R")));
        Map<String, Boolean> map = Map.of("P", false, "Q", false, "R", true);
        boolean result = f.accept(new EvaluateVisitor(map));
        assertFalse(result);
    }

    @Test
    public void testEvaluateExample() {
        // a ∧ ¬b with a=true, b=false should be true
        Formula f = new And(
                new Variable("a"),
                new Not(new Variable("b")));
        Map<String, Boolean> map = Map.of("a", true, "b", false);
        boolean result = f.accept(new EvaluateVisitor(map));
        assertTrue(result);
    }

    // Tests for lambda-based evaluation using FormulaUtils

    @Test
    public void testLambdaEvaluateVariable() {
        Formula var = new Variable("x");
        Map<String, Boolean> map = Map.of("x", true);
        boolean result = FormulaUtils.evaluate(var, map);
        assertTrue(result);
    }

    @Test
    public void testLambdaEvaluateNot() {
        Formula not = new Not(new Variable("x"));
        Map<String, Boolean> map = Map.of("x", true);
        boolean result = FormulaUtils.evaluate(not, map);
        assertFalse(result);
    }

    @Test
    public void testLambdaEvaluateAnd() {
        Formula and = new And(new Variable("x"), new Variable("y"));
        Map<String, Boolean> map = Map.of("x", true, "y", true);
        boolean result = FormulaUtils.evaluate(and, map);
        assertTrue(result);
    }

    @Test
    public void testLambdaEvaluateOr() {
        Formula or = new Or(new Variable("x"), new Variable("y"));
        Map<String, Boolean> map = Map.of("x", false, "y", true);
        boolean result = FormulaUtils.evaluate(or, map);
        assertTrue(result);
    }

    @Test
    public void testLambdaEvaluateComplexFormula() {
        // (P ∨ Q) ∧ ¬R with P=true, Q=false, R=false
        Formula f = new And(
                new Or(new Variable("P"), new Variable("Q")),
                new Not(new Variable("R")));
        Map<String, Boolean> map = Map.of("P", true, "Q", false, "R", false);
        boolean result = FormulaUtils.evaluate(f, map);
        assertTrue(result);
    }

    @Test
    public void testLambdaEvaluateMatchesTraditional() {
        // Verify lambda-based and traditional visitor produce same results
        Formula f = new And(
                new Variable("a"),
                new Not(new Variable("b")));
        Map<String, Boolean> map = Map.of("a", true, "b", false);

        boolean traditionalResult = f.accept(new EvaluateVisitor(map));
        boolean lambdaResult = FormulaUtils.evaluate(f, map);

        assertEquals(traditionalResult, lambdaResult);
    }

    @Test
    public void testMakeVisitorCreatesWorkingVisitor() {
        Formula f = new Variable("x");
        Map<String, Boolean> map = Map.of("x", true);

        Formula.Visitor<Boolean> visitor = Formula.makeVisitor(
                var -> map.get(var.name()),
                not -> !not.formula().accept(Formula.makeVisitor(
                        v -> map.get(v.name()),
                        n -> false,
                        a -> false,
                        o -> false)),
                and -> false,
                or -> false);

        boolean result = f.accept(visitor);
        assertTrue(result);
    }
}
