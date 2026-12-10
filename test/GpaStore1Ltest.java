import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.gpaStore.GPAStore;
import components.gpaStore.GPAStore1L;

/**
 * Test of GPAStore kernel methods, represented by GPAStore.
 */
public class GpaStore1Ltest {

    /**
     *
     * Creates and returns a {@code GPAStore} of the reference implementation
     * type with the given entries.
     *
     * @param args
     *            the boolean elements to be added to {@code GPAStore}
     * @return the constructed GPAStore
     * @requires entries in args are greater than 0.
     * @ensures createFromArgs = (args)
     */
    private GPAStore createFromArgs(String... args) {
        GPAStore g = new GPAStore1L();
        for (int i = 0; i < args.length; i++) {
            assert Double.valueOf(args[i]) > 0 : "Entries in args > 0";
            g.add(Double.valueOf(args[i]));
        }
        return g;
    }

    /**
     * Empty constuctor test.
     */
    @Test
    public void emptyTest() {
        GPAStore testG = new GPAStore1L();
        GPAStore refG = new GPAStore1L();
        assertEquals(testG, refG);
    }

    /**
     * Test add, when {@code this} is empty.
     */
    @Test
    public void addTestToEmpty() {
        GPAStore testG = new GPAStore1L();
        GPAStore refG = this.createFromArgs("3.4");

        final double x = 3.4;
        testG.add(x);
        assertEquals(testG, refG);
    }

    /**
     * Test add, with elements inside {@code this}.
     */
    @Test
    public void addTestToOccupied() {
        GPAStore testG = this.createFromArgs("3.4", "2.9", "1.2", "4.0");
        GPAStore refG = this.createFromArgs("3.4", "2.9", "1.2", "4.0", "3.4");

        final double x = 3.4;
        testG.add(x);
        assertEquals(testG, refG);
    }

    /**
     * Test adding, with elements inside {@code this} being in a different
     * order. Because order matters when comparing {@code GPAStore}, equals()
     * should return false.
     */
    @Test
    public void addTestDifferentOrder() {
        GPAStore testG = this.createFromArgs("3.4", "2.9", "1.2", "4.0");
        GPAStore refG = this.createFromArgs("1.2", "4.0", "2.9", "3.4");
        final double x = 3.4;
        testG.add(x);
        refG.add(x);
        assertTrue(!refG.equals(testG));
    }

    /**
     * Test removeFirst, with unique elements inside {@code this}.
     */
    @Test
    public void removeFirstTest() {
        GPAStore testG = this.createFromArgs("3.4", "2.9", "1.2", "4.0");
        GPAStore refG = this.createFromArgs("2.9", "1.2", "4.0");
        final double x = 3.4;
        double y = testG.removeFirst(x);
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Test removeFirst, with non-unique elements inside {@code this}.
     */
    @Test
    public void removeFirstTestDuplicateElements() {
        GPAStore testG = this.createFromArgs("3.4", "2.9", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        final double x = 2.9;
        double y = testG.removeFirst(x);
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Test removeFirst x, where x is not in {@code this}.
     */
    @Test
    public void removeFirstTestElementNotInThis() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        double y = testG.removeFirst(0);
        assertEquals(refG, testG);
        assertEquals(-1, y, 0);
    }

    /**
     * Test removeLast, with unique elements inside {@code this}.
     */
    @Test
    public void removeLastTest() {
        GPAStore testG = this.createFromArgs("3.4", "2.9", "1.2", "4.0");
        GPAStore refG = this.createFromArgs("2.9", "1.2", "4.0");
        final double x = 3.4;
        double y = testG.removeLast(x);
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Test removeFirst, with non-unique elements inside {@code this}.
     */
    @Test
    public void removeLastTestDuplicateElements() {
        GPAStore testG = this.createFromArgs("3.4", "2.9", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "2.9", "1.2", "4.0");

        final double x = 2.9;
        double y = testG.removeLast(x);
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Test removeFirst x, where x is not in {@code this}.
     */
    @Test
    public void removeLastTestElementNotInThis() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        double y = testG.removeFirst(0);
        assertEquals(refG, testG);
        assertEquals(-1, y, 0);
    }

    /**
     * Test identifying an element at a specified index in {@code this}.
     */
    @Test
    public void elementAtTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        double x = testG.elementAt(1);
        double y = refG.elementAt(1);
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Test length of {@code this}.
     */
    @Test
    public void lengthTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        int x = testG.length();
        int y = refG.length();
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Test length, when {@code this} is empty.
     */
    @Test
    public void lengthTestEmpty() {
        GPAStore testG = new GPAStore1L();

        int x = testG.length();
        assertEquals(x, 0, 0);
    }

}
