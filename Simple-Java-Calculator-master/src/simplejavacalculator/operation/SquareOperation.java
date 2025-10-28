package simplejavacalculator.operation;

public class SquareOperation implements OperationStrategy {
    @Override
    public Double execute(Double... numbers) {
        return numbers[0] * numbers[0];
    }
}