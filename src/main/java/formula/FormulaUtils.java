package formula;

import java.util.Map;

/**
 * Utility class containing helper methods for working with formulas,
 * including lambda-based visitor examples.
 */
public class FormulaUtils {

    /**
     * Evaluate a formula using a lambda-based visitor approach.
     * This demonstrates the concise functional style enabled by
     * Formula.makeVisitor().
     * 
     * @param formula the formula to evaluate
     * @param map     mapping from variable names to Boolean values.
     *                Must contain a key for every variable in the formula.
     * @return the Boolean value of the formula with variables substituted
     */
    public static boolean evaluate(Formula formula, Map<String, Boolean> map) {
        return formula.accept(Formula.makeVisitor(
                (Variable var) -> map.get(var.name()),
                (Not not) -> !evaluate(not.formula(), map),
                (And and) -> evaluate(and.left(), map) && evaluate(and.right(), map),
                (Or or) -> evaluate(or.left(), map) || evaluate(or.right(), map)));
    }
}
