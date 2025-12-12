package formula;

/**
 * Immutable type representing logical NOT.
 */
public class Not implements Formula {

    private final Formula formula;

    // Abstraction function:
    // AF(formula) = the negation of formula
    // Rep invariant:
    // formula is non-null
    // Safety from rep exposure:
    // all fields are private and final
    // formula is immutable (Formula is an immutable type)

    /**
     * Create a Not formula.
     * 
     * @param formula the formula to negate
     */
    public Not(Formula formula) {
        this.formula = formula;
        checkRep();
    }

    private void checkRep() {
        assert formula != null;
    }

    /**
     * @return the formula that is negated
     */
    public Formula formula() {
        return formula;
    }

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.on(this);
    }

    @Override
    public String toString() {
        return "¬" + formula;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Not))
            return false;
        Not that = (Not) obj;
        return this.formula.equals(that.formula);
    }

    @Override
    public int hashCode() {
        return formula.hashCode() + 1;
    }
}
