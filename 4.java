class MathOperations {
    int multiply(int a, int b) {
        return a * b;
    }

    int multiply(int a, int b, int c) {
        return a * b * c;
    }

    double multiply(double a, double b) {
        return a * b;
    }

    public static void main(String[] args) {
        MathOperations obj = new MathOperations();

        System.out.println("Multiplication of two integers: " + obj.multiply(5, 4));
        System.out.println("Multiplication of three integers: " + obj.multiply(2, 3, 4));
        System.out.println("Multiplication of two floating-point numbers: " + obj.multiply(2.5, 4.0));
    }
}
