package formula;

/**
 * Immutable type representing logical OR.
 */
public class Or implements Formula {

    private final Formula left;
    private final Formula right;

    // Abstraction function:
    // AF(left, right) = left OR right
    // Rep invariant:
    // left and right are non-null
    // Safety from rep exposure:
    // all fields are private and final
    // left and right are immutable (Formula is an immutable type)

    /**
     * Create an Or formula.
     * 
     * @param left  the left operand
     * @param right the right operand
     */
    public Or(Formula left, Formula right) {
        this.left = left;
        this.right = right;
        checkRep();
    }

    private void checkRep() {
        assert left != null;
        assert right != null;
    }

    /**
     * @return the left operand
     */
    public Formula left() {
        return left;
    }

    /**
     * @return the right operand
     */
    public Formula right() {
        return right;
    }

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.on(this);
    }

    @Override
    public String toString() {
        return "(" + left + " ∨ " + right + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Or))
            return false;
        Or that = (Or) obj;
        return this.left.equals(that.left) && this.right.equals(that.right);
    }

    @Override
    public int hashCode() {
        return left.hashCode() * 2 + right.hashCode() * 3;
    }
}
