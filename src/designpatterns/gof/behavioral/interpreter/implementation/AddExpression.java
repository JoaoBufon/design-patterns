package designpatterns.gof.behavioral.interpreter.implementation;

import java.util.Objects;

public final class AddExpression implements Expression {

    private final Expression left;
    private final Expression right;

    public AddExpression(Expression left, Expression right) {
        this.left = Objects.requireNonNull(left);
        this.right = Objects.requireNonNull(right);
    }

    @Override
    public int interpret() {
        return left.interpret() + right.interpret();
    }
}
