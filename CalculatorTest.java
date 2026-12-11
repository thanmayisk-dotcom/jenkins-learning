
public class CalculatorTest {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();

        int result = calculator.add(10, 20);

        if (result == 30) {
            System.out.println("TEST PASSED!");
        } else {
            System.out.println("TEST FAILED!");
        }
    }
}
