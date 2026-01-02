class Calculator {

    // Add two numbers
    void add(int a, int b) {
        System.out.println("Sum of two integers: " + (a + b));
    }

    // Add three numbers
    void add(int a, int b, int c) {
        System.out.println("Sum of three integers: " + (a + b + c));
    }

    // Add decimal numbers
    void add(float a, float b) {
        System.out.println("Sum of two floats: " + (a + b));
    }

    public static void main(String[] args) {

        Calculator c = new Calculator();

        c.add(10, 20);
        c.add(5, 10, 15);
        c.add(2.5f, 3.5f);
    }
}
