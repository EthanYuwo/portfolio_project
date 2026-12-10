package use;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

import components.gpaStore.GPAStore;
import components.gpaStore.GPAStore1L;
import components.map.Map;
import components.map.Map1L;

/**
 *
 * A client takes a list of GPAs and wishes to analyze the performence of their
 * students. They use the {@code gpaStore} component alongside others to assist
 * their work.
 */
public final class ImportingAndAnalyzeGrades {

    /**
     * Inital list of GPAs in an array of doubles.
     */
    private static final Double[] GPALIST = { 1.2, 3.2, 3.5, 2.3, 4.0, 2.9, 2.2,
            3.3, 1.4, 2.7, 2.8, 2.65, 3.23, 4.0, 1.0, 3.52, 3.5, 2.0 };

    /**
     * Splits a given GPAStore g in half.
     *
     * @param g
     *            The {@code GPAStore} to be halved.
     * @clears g
     * @ensure <pre>
     * a[0] = #g[0 ... |#g| / 2], a[1] = #g(|#g| / 2 ... |#g| - 1] if |#g| is odd.
     * a[0] = #g[0 ... |#g| / 2 - 1], a[1] = #g[|#g| / 2 ... |#g| - 1] otherwise.
     *          </pre>
     * @return An array list containing each half.
     */
    public static ArrayList<GPAStore> splitInHalf(GPAStore g) {
        ArrayList<GPAStore> a = new ArrayList<GPAStore>();
        GPAStore g0 = g.newInstance();
        GPAStore g1 = g.newInstance();
        int l = g.length();
        /**
         * Firstly separate g into 2, with g1 and g2 containing each half.
         */
        if (g.length() % 2 == 0) {
            for (int i = 0; i < l; i++) {
                if (i < l / 2) {
                    g0.add(g.removeFirst(g.min()));
                } else {
                    g1.add(g.removeFirst(g.min()));
                }
            }
        } else {
            for (int i = 0; i < l; i++) {
                if (i <= l / 2) {
                    g0.add(g.removeFirst(g.min()));
                } else {
                    g1.add(g.removeFirst(g.min()));
                }
            }
        }
        a.add(g0);
        a.add(g1);
        return a;
    }

    /**
     * Separates a {@code GPAStore} into an {@code arrayList}, with GPAStore
     * objects inside representing the 4 sections of a box plot.
     *
     * @param g
     * @clears g
     * @ensures a[0] = [min ... q1], a[1] = (g1 ... q2], a[2] = (q2 ... q3],
     *          a[3] = (q3 ... max]
     * @return an {@code ArrayList}, with elements being 4 {@code GPAStore}
     *         objects representing the quadrants of {@code g}.
     */
    public static ArrayList<GPAStore> boxPlot(GPAStore g) {
        ArrayList<GPAStore> a = splitInHalf(g);
        ArrayList<GPAStore> a2 = splitInHalf(a.get(0));
        ArrayList<GPAStore> a3 = splitInHalf(a.get(1));
        a2.addAll(a3);

        return a2;
    }

    /**
     * Rounds a given double to the nearest hundreth decimal place.
     *
     * @param d
     * @return the rounded double.
     */
    public static double round(double d) {
        BigDecimal bd = new BigDecimal(Double.toString(d));
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        double x = bd.doubleValue();
        return x;
    }

    /**
     * Takes a {@code GPAStore} and creates a string containing the summary
     * statistics for the object.
     *
     * @param g
     * @return a string of summary statistics for a given {@code GPAStore}
     */
    public static Map<String, Double> summaryStatistics(GPAStore g) {
        Map<String, Double> m = new Map1L<>();
        m.add("Average", round(g.average()));
        m.add("Median", round(g.median()));
        m.add("Range", round(g.max() - g.min()));
        m.add("Min", g.min());
        m.add("Max", g.max());
        /**
         * Calculating the interquartile range.
         */
        GPAStore temp = g.newInstance();
        for (int i = 0; i < g.length(); i++) {
            temp.add(g.elementAt(i));
        }
        ArrayList<GPAStore> a = boxPlot(temp);
        double q1, q3 = 0;
        if (a.get(0).length() + a.get(1).length() % 2 == 0) {
            q1 = a.get(0).max() + a.get(1).min() / 2;
            q3 = a.get(2).max() + a.get(3).min() / 2;
        } else {
            q1 = a.get(0).max();
            q3 = a.get(2).max();
        }
        m.add("IQR", round(q3 - q1));
        return m;
    }

    /**
     * Main method.
     *
     * @param args
     */
    public static void main(String[] args) {
        GPAStore g = new GPAStore1L();
        for (Double x : GPALIST) {
            g.add(x);
        }
        Map<String, Double> m = summaryStatistics(g);
        System.out.println(m);
    }
}
