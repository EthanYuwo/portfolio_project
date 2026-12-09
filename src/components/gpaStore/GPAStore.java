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
     * @ensures {|this| = |#this|}
     */
    double average();

    /**
     * The gpa that shows up at the middle.
     *
     * @return the highest gpa
     * @requires {@code this /= <>}
     * @ensures {|this| = |#this|}
     */
    double median();

    /**
     * Elements in this sorted from lowest to highest.
     *
     * @updates this
     * @requires {@code this /= <>}
     * @ensures {|this| = |#this|}
     */
    void sort();

    /**
     * Returns the top i percent of GPAs in this.
     *
     * @param i
     * @return {@code GPAStore} containing the top i percent of GPAs in this.
     * @updates this
     * @ensures |this| = |#this| * (1 - i * 0.01)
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
