package formula;

import java.util.HashSet;
import java.util.Set;

/**
 * Visitor that returns all variable names in a formula.
 */
public class VariablesInFormula implements Formula.Visitor<Set<String>> {

    @Override
    public Set<String> on(Variable var) {
        return Set.of(var.name());
    }

    @Override
    public Set<String> on(Not not) {
        return not.formula().accept(this);
    }

    @Override
    public Set<String> on(And and) {
        return setUnion(and.left().accept(this), and.right().accept(this));
    }

    @Override
    public Set<String> on(Or or) {
        return setUnion(or.left().accept(this), or.right().accept(this));
    }

    /**
     * @return the union of set1 and set2
     */
    private static <E> Set<E> setUnion(Set<E> set1, Set<E> set2) {
        Set<E> result = new HashSet<>(set1);
        result.addAll(set2);
        return result;
    }
}
