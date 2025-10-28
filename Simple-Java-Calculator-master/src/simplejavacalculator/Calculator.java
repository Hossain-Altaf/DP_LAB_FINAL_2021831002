/**
 * @name        Simple Java Calculator
 * @package     ph.calculator
 * @file        Main.java
 * @author      SORIA Pierre-Henry
 * @email       pierrehs@hotmail.com
 * @link        http://github.com/pH-7
 * @copyright   Copyright Pierre-Henry SORIA, All Rights Reserved.
 * @license     Apache (http://www.apache.org/licenses/LICENSE-2.0)
 */

package simplejavacalculator;

import simplejavacalculator.operation.*;
import static java.lang.Double.NaN;
import static java.lang.Math.log;
import static java.lang.Math.log10;
import static java.lang.Math.pow;
import java.util.HashMap;
import java.util.Map;

public class Calculator {

    public enum BiOperatorModes {
        normal, add, minus, multiply, divide, xpowerofy 
    }

    public enum MonoOperatorModes {
        square, squareRoot, oneDividedBy, cos, sin, tan, log, rate, abs, ln
    }

    private Double num1, num2;
    private BiOperatorModes mode = BiOperatorModes.normal;
    private final Map<BiOperatorModes, OperationStrategy> biOperationStrategies;
    private final Map<MonoOperatorModes, OperationStrategy> monoOperationStrategies;

    public Calculator() {
        biOperationStrategies = new HashMap<>();
        biOperationStrategies.put(BiOperatorModes.add, new AddOperation());
        biOperationStrategies.put(BiOperatorModes.minus, new SubtractOperation());
        biOperationStrategies.put(BiOperatorModes.multiply, new MultiplyOperation());
        biOperationStrategies.put(BiOperatorModes.divide, numbers -> numbers[0] / numbers[1]);
        biOperationStrategies.put(BiOperatorModes.xpowerofy, numbers -> pow(numbers[0], numbers[1]));

        monoOperationStrategies = new HashMap<>();
        monoOperationStrategies.put(MonoOperatorModes.square, new SquareOperation());
        monoOperationStrategies.put(MonoOperatorModes.squareRoot, numbers -> Math.sqrt(numbers[0]));
        monoOperationStrategies.put(MonoOperatorModes.oneDividedBy, numbers -> 1 / numbers[0]);
        monoOperationStrategies.put(MonoOperatorModes.cos, numbers -> Math.cos(Math.toRadians(numbers[0])));
        monoOperationStrategies.put(MonoOperatorModes.sin, numbers -> Math.sin(Math.toRadians(numbers[0])));
        monoOperationStrategies.put(MonoOperatorModes.tan, numbers -> {
            if (numbers[0] == 0 || numbers[0] % 180 == 0) return 0.0;
            if (numbers[0] % 90 == 0 && numbers[0] % 180 != 0) return NaN;
            return Math.tan(Math.toRadians(numbers[0]));
        });
        monoOperationStrategies.put(MonoOperatorModes.log, numbers -> log10(numbers[0]));
        monoOperationStrategies.put(MonoOperatorModes.ln, numbers -> log(numbers[0]));
        monoOperationStrategies.put(MonoOperatorModes.rate, numbers -> numbers[0] / 100);
        monoOperationStrategies.put(MonoOperatorModes.abs, numbers -> Math.abs(numbers[0]));
    }

    private Double calculateBiImpl() {
        if (mode.equals(BiOperatorModes.normal)) {
            return num2;
        }
        
        OperationStrategy strategy = biOperationStrategies.get(mode);
        if (strategy != null) {
            return strategy.execute(num1, num2);
        }
        
        throw new Error("Invalid operation mode");
    }

    public Double calculateBi(BiOperatorModes newMode, Double num) {
        if (mode.equals(BiOperatorModes.normal)) {
            num2 = 0.0;
            num1 = num;
            mode = newMode;
            return NaN;
        } else {
            num2 = num;
            num1 = calculateBiImpl();
            mode = newMode;
            return num1;
        }
    }

    public Double calculateEqual(Double num) {
        return calculateBi(BiOperatorModes.normal, num);
    }

    public Double reset() {
        num2 = 0.0;
        num1 = 0.0;
        mode = BiOperatorModes.normal;
        return NaN;
    }
    
    public Double calculateMono(MonoOperatorModes newMode, Double num) {
        OperationStrategy strategy = monoOperationStrategies.get(newMode);
        if (strategy != null) {
            return strategy.execute(num);
        }
        throw new Error("Invalid mono operation mode");
    }

}

