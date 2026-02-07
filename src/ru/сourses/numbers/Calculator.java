package ru.сourses.numbers;

enum Operation {
    ADD, SUBTRACT, MULTIPLY, DIVIDE;

    int apply(int x, int y) {
        switch(this) {
            case ADD: return x + y;
            case SUBTRACT: return x - y;
            case MULTIPLY: return x * y;
            case DIVIDE: return x / y;
            default: throw new IllegalStateException();
        }
    }
}

public class Calculator {
//    public double sumAll(Number... numbers) {
//        double sum = 0.0;
//        for (Number num : numbers) {
//            sum += num.doubleValue();
//        }
//        return sum;

    static int op(int x, int y, Operation operation) {
        return operation.apply(x, y);
    }

    public static void main(String[] args) {
        // Вместо op(1, 2, 1) теперь:
        System.out.println(op(1, 2, Operation.ADD));
        System.out.println(op(5, 3, Operation.SUBTRACT));
        System.out.println(op(4, 3, Operation.MULTIPLY));
        System.out.println(op(10, 2, Operation.DIVIDE));
    }
}


