package formula;

/**
 * Immutable type representing a propositional variable.
 */
public class Variable implements Formula {

    private final String name;

    // Abstraction function:
    // AF(name) = a Boolean variable with the given name
    // Rep invariant:
    // name is non-null and non-empty
    // Safety from rep exposure:
    // all fields are private, final, and immutable

    /**
     * Create a Variable.
     * 
     * @param name the name of the variable
     */
    public Variable(String name) {
        this.name = name;
        checkRep();
    }

    private void checkRep() {
        assert name != null;
        assert !name.isEmpty();
    }

    /**
     * @return the name of this variable
     */
    public String name() {
        return name;
    }

    @Override
    public <R> R accept(Visitor<R> visitor) {
        return visitor.on(this);
    }

    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Variable))
            return false;
        Variable that = (Variable) obj;
        return this.name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}
