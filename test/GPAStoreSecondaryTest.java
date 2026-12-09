import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import components.gpaStore.GPAStore;
import components.gpaStore.GPAStore1L;

/**
 *
 * Test of GPAStore secondary methods, represented by GPAStore1L.
 */
public class GPAStoreSecondaryTest {
    /**
     *
     * Creates and returns a {@code GPAStore} of the reference implementation
     * type with the given entries.
     *
     * @param args
     *            the boolean elements to be added to {@code GPAStore}
     * @return the constructed GPAStore
     * @reuires entries in args are greater than 0.
     * @ensures createFromArgs = [pairs in args]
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
     * Average test.
     */
    @Test
    public void averageTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        double x = testG.average();
        double y = refG.average();
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Median test.
     */
    @Test
    public void medianTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");

        double x = testG.median();
        double y = refG.median();
        assertEquals(refG, testG);
        assertEquals(x, y, 0);
    }

    /**
     * Median test, where elements in {@code this} have a different order.
     */
    @Test
    public void medianTestDifferentOrder() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("2.9", "1.2", "3.4", "4.0");

        double x = testG.median();
        double y = refG.median();

        /**
         * Ensure the order of testG and refG are maintained and were not
         * sorted.
         */
        assertTrue(!refG.equals(testG));
        assertEquals(x, y, 0);
    }

    /**
     * topPercent test.
     */
    @Test
    public void topPercentTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "4.0", "2.9", "1.2");
        final int p = 50;
        GPAStore x = testG.topPercent(p);
        GPAStore y = refG.topPercent(p);
        assertEquals(x, y);

    }

    /**
     * sort test.
     */
    @Test
    public void sortTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("1.2", "4.0", "3.4", "2.9");
        testG.sort();
        refG.sort();
        assertEquals(testG, refG);
    }

    /**
     * max Test.
     */
    @Test
    public void maxTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("1.2", "4.0", "3.4", "2.9");
        double x = testG.max();
        double y = refG.max();
        assertEquals(x, y, 0);
    }

    /**
     * min Test.
     */
    @Test
    public void minTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("1.2", "4.0", "3.4", "2.9");
        double x = testG.min();
        double y = refG.min();
        assertEquals(x, y, 0);
    }

    /**
     * equals Test.
     */
    @Test
    public void equalsTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        assertTrue(testG.equals(refG));
    }

    /**
     * equals Test, where elements in {@code refG} are differently ordered.
     */
    @Test
    public void equalsTestDifferentOrder() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("1.2", "3.4", "4.0", "2.9");
        assertTrue(!testG.equals(refG));
    }

    /**
     * hashCode Test.
     */
    @Test
    public void hashCodeTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        int x = testG.hashCode();
        int y = refG.hashCode();
        assertEquals(x, y);
    }

    /**
     * hashCode Test, where elements in {@code refG} are differently ordered.
     */
    @Test
    public void hashCodeTestDifferentOrder() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("1.2", "3.4", "4.0", "2.9");
        int x = testG.hashCode();
        int y = refG.hashCode();
        assertTrue(x != y);
    }

    /**
     * toString Test.
     */
    @Test
    public void toStringTest() {
        GPAStore testG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        GPAStore refG = this.createFromArgs("3.4", "1.2", "4.0", "2.9");
        String x = testG.toString();
        String y = refG.toString();
        assertTrue(x.equals(y));
    }
}
