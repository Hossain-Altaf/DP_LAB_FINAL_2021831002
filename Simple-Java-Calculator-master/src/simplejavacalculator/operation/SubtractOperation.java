package simplejavacalculator.operation;

public class SubtractOperation implements OperationStrategy {
    @Override
    public Double execute(Double... numbers) {
        return numbers[0] - numbers[1];
    }
}