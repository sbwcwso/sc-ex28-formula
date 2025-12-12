package formula;

import java.util.function.Function;

/**
 * Recursive data type representing Boolean formulas.
 * 
 * Formula = Variable(name:String)
 * + Not(formula:Formula)
 * + And(left:Formula, right:Formula)
 * + Or(left:Formula, right:Formula)
 */
public interface Formula {

    /**
     * Visitor interface for implementing operations on Formula.
     * 
     * @param <R> the return type of the visitor operation
     */
    public interface Visitor<R> {
        /**
         * Visit a Variable.
         * 
         * @param var the Variable to visit
         * @return the result of visiting var
         */
        public R on(Variable var);

        /**
         * Visit a Not.
         * 
         * @param not the Not to visit
         * @return the result of visiting not
         */
        public R on(Not not);

        /**
         * Visit an And.
         * 
         * @param and the And to visit
         * @return the result of visiting and
         */
        public R on(And and);

        /**
         * Visit an Or.
         * 
         * @param or the Or to visit
         * @return the result of visiting or
         */
        public R on(Or or);
    }

    /**
     * Accept a visitor to perform an operation on this Formula.
     * 
     * @param <R>     the return type of the visitor operation
     * @param visitor the visitor to accept
     * @return the result of the visitor operation
     */
    public <R> R accept(Visitor<R> visitor);

    /**
     * Factory method to create a visitor from lambda expressions.
     * This allows writing visitors in a more concise, functional style.
     * 
     * @param <R>        the return type of the visitor
     * @param onVariable function to handle Variable nodes
     * @param onNot      function to handle Not nodes
     * @param onAnd      function to handle And nodes
     * @param onOr       function to handle Or nodes
     * @return a visitor object whose on(T) method calls the onT function parameter,
     *         for all T that are concrete variants of Formula
     */
    public static <R> Visitor<R> makeVisitor(
            Function<Variable, R> onVariable,
            Function<Not, R> onNot,
            Function<And, R> onAnd,
            Function<Or, R> onOr) {
        return new Visitor<R>() {
            public R on(Variable var) {
                return onVariable.apply(var);
            }

            public R on(Not not) {
                return onNot.apply(not);
            }

            public R on(And and) {
                return onAnd.apply(and);
            }

            public R on(Or or) {
                return onOr.apply(or);
            }
        };
    }
}
