package simplejavacalculator.operation;

public class AddOperation implements OperationStrategy {
    @Override
    public Double execute(Double... numbers) {
        if (numbers.length < 2) return numbers[0];
        return numbers[0] + numbers[1];
    }
}