package devops.demo1.computation_demo;

import static org.junit.jupiter.api.Assertions.*;

import java.util.stream.Stream;

import org.junit.jupiter.api.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CalculatorTest {

    private Calculator calculator;
    private static int testCounter = 1;

    @BeforeAll
    void beforeAll() {
        System.out.println("[Before All] Calculator Test suite starting ... by Quincey Jones");
    }

    @AfterAll
    void afterAll() {
        System.out.println("[After All] completed " + (testCounter - 1) + " test invocations by Quincey Jones.");
    }

    @BeforeEach
    void beforeEach(TestInfo testInfo) {
        calculator = new Calculator();
        String displayName = testInfo.getDisplayName();
        System.out.println("[Before Each] Starting Test #" + testCounter + ": " + displayName);
    }

    @AfterEach
    void afterEach(TestInfo testInfo) {
        String displayName = testInfo.getDisplayName();
        System.out.println("[After Each] Finished Test #" + testCounter + ": " + displayName);
        testCounter++;
    }

    // --- ADD ---
    @ParameterizedTest(name = "{0} + {1} = {2}")
    @DisplayName("{0} + {1} = {2}")
    @MethodSource("provideAddData")
    void add_twoNumbers(int input1, int input2, int expected) {
        int result = calculator.add(input1, input2);
        assertEquals(expected, result);
    }

    static Stream<Arguments> provideAddData() {
        return Stream.of(
            Arguments.of(100, 2, 102),
            Arguments.of(100, -2, 98),
            Arguments.of(-100, 2, -98),
            Arguments.of(-100, -2, -102)
        );
    }

    // --- SUBTRACT ---
    @ParameterizedTest(name = "{0} - {1} = {2}")
    @DisplayName("{0} - {1} = {2}")
    @CsvSource({
        "100, 2, 98",
        "100, -2, 102",
        "-100, 2, -102",
        "-100, -2, -98"
    })
    void subtract_twoNumbers(int input1, int input2, int expected) {
        int result = calculator.subtract(input1, input2);
        assertEquals(expected, result);
    }

    // --- MULTIPLY ---
    @ParameterizedTest(name = "{0} * {1} = {2}")
    @DisplayName("{0} * {1} = {2}")
    @CsvFileSource(resources = "/multiply-data.csv", numLinesToSkip = 1)
    void multiply_twoNumbers(int input1, int input2, int expected) {
        int result = calculator.multiply(input1, input2);
        assertEquals(expected, result);
    }

    // --- DIVIDE (Negative) ---
    @Test
    @DisplayName("divide_byZero()")
    void testDivideByZero() {
        Exception exception = assertThrows(ArithmeticException.class, () -> {
            calculator.divide(10, 0);
        });
        assertEquals("Cannot divide by zero", exception.getMessage());
    }
    
    @Test
    @DisplayName("divide_twoNumbers()")
    void divide_twoNumbers() {
        int result = calculator.divide(10, 2);
        assertEquals(5, result);
    }
}

}
