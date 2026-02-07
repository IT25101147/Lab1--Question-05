public class Calculator {
    public int add(int n1, int n2) {
        return n1 + n2;
    }
    public int multiply(int n1, int n2) {
        return n1 * n2;
    }
    public int square(int n1) {
        return n1 * n1;
    }
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();

        // Calculate (3*4 + 5*7)^2 [cite: 93]
        int res1 = myCalc.square(myCalc.add(myCalc.multiply(3, 4), myCalc.multiply(5, 7)));
        System.out.println("Result 1: " + res1);

        // Calculate (4+7)^2 + (8+3)^2 [cite: 94]
        int res2 = myCalc.add(myCalc.square(myCalc.add(4, 7)), myCalc.square(myCalc.add(8, 3)));
        System.out.println("Result 2: " + res2);
    }
}