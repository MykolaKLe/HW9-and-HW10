import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MethodsForTest {

    public static int parseAndSum(String s1, String s2) {

        if (s1 == null || s2 == null) {
            return 0;
        }

        if (s1.isBlank() || s2.isBlank()) {
            return 0;
        }

        try {
            int number1 = Integer.parseInt(s1);
            int number2 = Integer.parseInt(s2);

            return number1 + number2;
        } catch (NumberFormatException e) {
            return 0;
        }
    }


    @Test
    public void parseAndSumTest() {

        int res = MethodsForTest.parseAndSum("12", "3");
        assertEquals(15, res);

        res = MethodsForTest.parseAndSum("10", "20");
        assertEquals(30, res);

        res = MethodsForTest.parseAndSum("-5", "10");
        assertEquals(5, res);

        res = MethodsForTest.parseAndSum(null, "3");
        assertEquals(0, res);

        res = MethodsForTest.parseAndSum("12", null);
        assertEquals(0, res);

        res = MethodsForTest.parseAndSum("", "3");
        assertEquals(0, res);

        res = MethodsForTest.parseAndSum(" ", "3");
        assertEquals(0, res);

        res = MethodsForTest.parseAndSum("abc", "3");
        assertEquals(0, res);

        res = MethodsForTest.parseAndSum("12", "abc");
        assertEquals(0, res);
    }
}