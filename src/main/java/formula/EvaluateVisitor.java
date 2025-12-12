package formula;

import java.util.Map;

/**
 * Visitor that evaluates a formula given variable assignments.
 */
public class EvaluateVisitor implements Formula.Visitor<Boolean> {

    private final Map<String, Boolean> map;

    // Abstraction function:
    // AF(map) = a function that evaluates formulas by substituting
    // variables with their values in map
    // Rep invariant:
    // map is non-null
    // Safety from rep exposure:
    // map is private and never returned

    /**
     * Create an EvaluateVisitor.
     * 
     * @param map mapping from variable names to Boolean values.
     *            Must contain a key for every variable in any formula
     *            that this visitor will be used on.
     */
    public EvaluateVisitor(Map<String, Boolean> map) {
        this.map = map;
        checkRep();
    }

    private void checkRep() {
        assert map != null;
    }

    @Override
    public Boolean on(Variable var) {
        return map.get(var.name());
    }

    @Override
    public Boolean on(Not not) {
        return !not.formula().accept(this);
    }

    @Override
    public Boolean on(And and) {
        return and.left().accept(this) && and.right().accept(this);
    }

    @Override
    public Boolean on(Or or) {
        return or.left().accept(this) || or.right().accept(this);
    }
}
