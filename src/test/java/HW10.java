import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class HW10 {

    public static String concatWithSym(String s1, String s2, char sym) {

        if (s1 == null || s2 == null) {
            return null;
        }

        return s1 + sym + s2;
    }

    public static String concatStrs(String[] ar1, String[] ar2, int index1, int index2) {

        if (ar1 == null || ar2 == null
                || ar1.length == 0 || ar2.length == 0
                || index1 < 0 || index2 < 0
                || index1 >= ar1.length || index2 >= ar2.length
                || ar1[index1] == null || ar2[index2] == null) {
            return null;
        }

        return ar1[index1] + ar2[index2];
    }

    @Test
    public void concatWithSymTest() {

        String res = HW10.concatWithSym("hello", "money", '#');
        assertEquals("hello#money", res);

        res = HW10.concatWithSym("hi", "bye", '-');
        assertEquals("hi-bye", res);

        res = HW10.concatWithSym("", "money", '#');
        assertEquals("#money", res);

        res = HW10.concatWithSym("hello", "", '#');
        assertEquals("hello#", res);

        res = HW10.concatWithSym(null, "money", '#');
        assertNull(res);

        res = HW10.concatWithSym("hello", null, '#');
        assertNull(res);
    }

    @Test
    public void concatStrsTest() {

        String[] ar1 = {"hello", "bye", "money", "happy"};
        String[] ar2 = {"yes", "no", "maybe"};

        String res = HW10.concatStrs(ar1, ar2, 2, 1);
        assertEquals("moneyno", res);

        res = HW10.concatStrs(ar1, ar2, 0, 0);
        assertEquals("helloyes", res);

        res = HW10.concatStrs(ar1, ar2, 1, 2);
        assertEquals("byemaybe", res);

        res = HW10.concatStrs(ar1, ar2, 3, 1);
        assertEquals("happyno", res);

        res = HW10.concatStrs(null, ar2, 2, 1);
        assertNull(res);

        res = HW10.concatStrs(ar1, null, 2, 1);
        assertNull(res);

        String[] emptyArray = {};
        res = HW10.concatStrs(emptyArray, ar2, 0, 1);
        assertNull(res);

        res = HW10.concatStrs(ar1, emptyArray, 0, 1);
        assertNull(res);

        res = HW10.concatStrs(ar1, ar2, -1, 1);
        assertNull(res);

        res = HW10.concatStrs(ar1, ar2, 2, -1);
        assertNull(res);

        res = HW10.concatStrs(ar1, ar2, 10, 1);
        assertNull(res);

        res = HW10.concatStrs(ar1, ar2, 2, 10);
        assertNull(res);

        String[] arWithNull = {"hello", null, "money"};
        res = HW10.concatStrs(arWithNull, ar2, 1, 1);
        assertNull(res);

        String[] ar2WithNull = {"yes", null, "maybe"};
        res = HW10.concatStrs(ar1, ar2WithNull, 2, 1);
        assertNull(res);
    }
}