package components.gpaStore;

/**
 * {@code GPAStoreKernel} enhanced with secondary methods.
 */
public interface GPAStore extends GPAStoreKernel {

    /**
     * The average gpa.
     *
     * @return the highest gpa
     * @requires {@code this /= <>}
     * @ensures |this| = |#this|
     */
    double average();

    /**
     * The gpa that shows up at the middle.
     *
     * @return the highest gpa
     * @requires {@code this /= <>}
     * @ensures |this| = |#this|
     */
    double median();

    /**
     * Elements in this sorted from lowest to highest.
     *
     * @updates {@code this}
     * @requires {@code this /= <>}
     * @ensures <pre>
     * {@code isPermutation(this, #this) and
     * for all i, j: double
     *      where (0 <= i  and  i < j  and  j < |this|)
     *      (this[i] <= this[j])}
     * </pre>
     */
    void sort();

    /**
     * Returns the top i percent of GPAs in this.
     *
     * @param i
     *            percent of elements to be taken in {@code this}
     * @return {@code GPAStore} containing the top i percent of GPAs in
     *         {@code this}.
     * @updates this
     * @ensures <pre>
     * {@code |this| = |#this| * (1 - i * 0.01) and
     * #this = this * #this.sort()[|#this| * (1 - i * 0.01), |#this|)
     * }
     * </pre>
     */
    GPAStore topPercent(int i);

    /**
     * The highest gpa.
     *
     * @return the highest gpa in this
     * @requires {@code this /= <>}
     */
    double max();

    /**
     * The lowest gpa.
     *
     * @return the lowest gpa in this
     * @requires {@code this /= <>}
     */
    double min();

}
