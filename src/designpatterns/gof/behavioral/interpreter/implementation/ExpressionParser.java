package designpatterns.gof.behavioral.interpreter.implementation;

/** Builds an expression tree for the grammar: integer ((+|-) integer)*. */
public final class ExpressionParser {

    public Expression parse(String source) {
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("Informe uma expressão.");
        }
        String[] tokens = source.trim().split("\\s+");
        if (tokens.length % 2 == 0) {
            throw new IllegalArgumentException("Use o formato: número + número - número.");
        }

        Expression expression = number(tokens[0]);
        for (int index = 1; index < tokens.length; index += 2) {
            Expression right = number(tokens[index + 1]);
            if ("+".equals(tokens[index])) {
                expression = new AddExpression(expression, right);
            } else if ("-".equals(tokens[index])) {
                expression = new SubtractExpression(expression, right);
            } else {
                throw new IllegalArgumentException("Operador não suportado: " + tokens[index]);
            }
        }
        return expression;
    }

    private Expression number(String token) {
        try {
            return new NumberExpression(Integer.parseInt(token));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Número inválido: " + token, exception);
        }
    }
}
