class Calculator {
    int subtract(int a, int b) {
        return a - b;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    int subtract(int a, int b, int c) {
        return a - b - c;
    }
}

class calculator1 {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println(calc.subtract(10, 5));
        System.out.println(calc.subtract(10.5, 4.2));
        System.out.println(calc.subtract(20, 12, 5));
    }
}
