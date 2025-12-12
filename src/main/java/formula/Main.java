package formula;

import java.util.Map;
import java.util.Set;

/**
 * Example usage of Boolean Formula with Visitor pattern.
 */
public class Main {

    public static void main(String[] args) {
        // Example from the reading: (P ∨ Q) ∧ ¬R
        Formula f = new And(
                new Or(new Variable("P"), new Variable("Q")),
                new Not(new Variable("R")));

        System.out.println("Formula: " + f);
        System.out.println();

        // Get all variables in the formula
        Set<String> variables = f.accept(new VariablesInFormula());
        System.out.println("Variables in formula: " + variables);
        System.out.println();

        // Evaluate the formula with different variable assignments using traditional
        // visitor
        Map<String, Boolean> assignment1 = Map.of(
                "P", true,
                "Q", false,
                "R", false);
        boolean result1 = f.accept(new EvaluateVisitor(assignment1));
        System.out.println("With " + assignment1 + ": " + result1);

        Map<String, Boolean> assignment2 = Map.of(
                "P", false,
                "Q", false,
                "R", true);
        boolean result2 = f.accept(new EvaluateVisitor(assignment2));
        System.out.println("With " + assignment2 + ": " + result2);

        Map<String, Boolean> assignment3 = Map.of(
                "P", false,
                "Q", true,
                "R", false);
        boolean result3 = f.accept(new EvaluateVisitor(assignment3));
        System.out.println("With " + assignment3 + ": " + result3);

        System.out.println();
        System.out.println("=== Lambda-based Visitor with FormulaUtils.evaluate() ===");
        System.out.println();

        // Example 1: Simple formula using FormulaUtils.evaluate()
        Formula f2 = new And(
                new Variable("a"),
                new Not(new Variable("b")));

        System.out.println("Formula: " + f2);
        Set<String> vars2 = f2.accept(new VariablesInFormula());
        System.out.println("Variables: " + vars2);

        Map<String, Boolean> assignment4 = Map.of("a", true, "b", false);
        boolean result4 = FormulaUtils.evaluate(f2, assignment4);
        System.out.println("With " + assignment4 + ": " + result4);

        Map<String, Boolean> assignment5 = Map.of("a", true, "b", true);
        boolean result5 = FormulaUtils.evaluate(f2, assignment5);
        System.out.println("With " + assignment5 + ": " + result5);

        System.out.println();

        // Example 2: More complex formula - same as f above
        Map<String, Boolean> assignment6 = Map.of("P", true, "Q", false, "R", false);
        boolean result6 = FormulaUtils.evaluate(f, assignment6);
        System.out.println("Complex formula " + f + ":");
        System.out.println("With " + assignment6 + ": " + result6);

        System.out.println();
        System.out.println("=== Using makeVisitor() Directly ===");
        System.out.println();

        // Example: Create a custom visitor inline to count formula size (number of
        // nodes)
        Formula f3 = new And(new Or(new Variable("x"), new Variable("y")), new Not(new Variable("z")));
        int size = countNodes(f3);

        System.out.println("Formula: " + f3);
        System.out.println("Number of nodes: " + size);

        System.out.println();

        // Example 2: Use makeVisitor to transform formula to a different representation
        // (convert to Polish Notation: operator comes before operands)

        System.out.println("Polish Notation: " + formulaToPolish(f3));

        System.out.println();

        // Example 3: Count how many variables appear in the formula (with duplication)

        System.out.println("Variable occurrences in formula: " + countVariables(f3));
        System.out.println();

        // Example 4: Count number of Nand in equivalent formula using only Nand
        System.out.println("Number of Nand in equivalent formula: " + countNand(f3));
        System.out.println();
    }

    // Helper method for converting formula to Polish Notation
    private static String formulaToPolish(Formula formula) {
        return formula.accept(Formula.makeVisitor(
                var -> var.name(),
                not -> "NOT " + formulaToPolish(not.formula()),
                and -> "AND " + formulaToPolish(and.left()) + " " + formulaToPolish(and.right()),
                or -> "OR " + formulaToPolish(or.left()) + " " + formulaToPolish(or.right())));
    }

    // Helper method for counting variable occurrences (with duplication)
    private static int countVariables(Formula formula) {
        return formula.accept(Formula.makeVisitor(
                var -> 1,
                not -> countVariables(not.formula()),
                and -> countVariables(and.left()) + countVariables(and.right()),
                or -> countVariables(or.left()) + countVariables(or.right())));
    }

    // Helper method for counting the numbers of Nand in the equivalent formula use
    // only Nand
    private static int countNand(Formula formula) {
        return formula.accept(Formula.makeVisitor(
                var -> 0,
                not -> 1 + countNand(not.formula()),
                and -> 2 + countNand(and.left()) + countNand(and.right()),
                or -> 3 + countNand(or.left()) + countNand(or.right())));
    }

    // Helper method for counting nodes in a formula
    private static int countNodes(Formula formula) {
        return formula.accept(Formula.makeVisitor(
                var -> 1,
                not -> 1 + countNodes(not.formula()),
                and -> 1 + countNodes(and.left()) + countNodes(and.right()),
                or -> 1 + countNodes(or.left()) + countNodes(or.right())));
    }
}
