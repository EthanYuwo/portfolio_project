package use;

import components.gpaStore.GPAStore;
import components.gpaStore.GPAStore1L;
import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumberSecondary;

/**
 * {@code NaturalNumber} represented as a {@code GPAStore} with implementations
 * of primary methods.
 *
 * @convention <pre>
 * [all elements of $this.rep are '0' through '9']
 *             </pre>
 *
 * @correspondence <pre>
 * this = [if $this.rep = (0) then 0
 *         else the decimal number whose ordinary digits are the elements in
 *         $this.rep in order from left to right]
 *                 </pre>
 *
 * @author Ethan Yuwono
 *
 */
public class NaturalNumberOnGPAStore extends NaturalNumberSecondary {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Representation of {@code this}.
     */
    private GPAStore rep;

    /**
     * Adds onto the end of a {@code GPAStore} the digits of a given integer i.
     *
     * @param digits
     *            the digits
     * @param i
     *            the integer to convert
     * @updates digits
     * @requires i >= 0
     * @ensures digits = #digits * STRING_OF_DIGITS(i)
     */
    private static void createRepFromInt(GPAStore digits, int i) {
        int lastDigit = i % RADIX;
        createRepFromInt(digits, i / RADIX);
        digits.add(lastDigit);
    }

    /**
     * Adds onto the end of a {@code GPAStore} the digits of a given
     * {@code String} s.
     *
     * @param digits
     *            the digits
     * @param s
     *            the {@code String} to convert
     * @updates digits
     * @requires there exists n: NATURAL (s = TO_STRING(n))
     * @ensures <pre>
     * there exists n: NATURAL
     *  (s = TO_STRING(n)  and  digits = #digits * STRING_OF_DIGITS(n))
     * </pre>
     */
    private static void createRepFromString(GPAStore digits, String s) {
        if (s.length() > 1) {
            createRepFromString(digits, s.substring(0, s.length() - 1));
        }
        digits.add(Character.digit(s.charAt(s.length() - 1), RADIX));
    }

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.rep = new GPAStore1L();

    }

    /*
     * Constructors -----------------------------------------------------------
     */

    /**
     * No-argument constructor.
     */
    public NaturalNumberOnGPAStore() {
        this.createNewRep();

    }

    /**
     * Constructor from {@code int}.
     *
     * @param i
     *            {@code int} to initialize from
     */
    public NaturalNumberOnGPAStore(int i) {
        assert i >= 0 : "Violation of: i >= 0";
        this.rep = new GPAStore1L();
        createRepFromInt(this.rep, i);

    }

    /**
     * Constructor from {@code String}.
     *
     * @param s
     *            {@code String} to initialize from
     */
    public NaturalNumberOnGPAStore(String s) {
        assert s != null : "Violation of: s is not null";
        assert s.matches("0|[1-9]\\d*") : ""
                + "Violation of: there exists n: NATURAL (s = TO_STRING(n))";
        this.rep = new GPAStore1L();
        createRepFromString(this.rep, s);

    }

    /**
     * Constructor from {@code NaturalNumber}.
     *
     * @param n
     *            {@code NaturalNumber} to initialize from
     */
    public NaturalNumberOnGPAStore(NaturalNumber n) {
        assert n != null : "Violation of: n is not null";
        this.rep = new GPAStore1L();
        String s = n.toString();
        createRepFromString(this.rep, s);
    }

    /*
     * Standard methods -------------------------------------------------------
     */

    @Override
    public final NaturalNumber newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(NaturalNumber source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof NaturalNumberOnGPAStore : ""
                + "Violation of: source is of dynamic type NaturalNumberExample";
        /*
         * This cast cannot fail since the assert above would have stopped
         * execution in that case.
         */
        NaturalNumberOnGPAStore localSource = (NaturalNumberOnGPAStore) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    /*
     * Kernel methods ---------------------------------------------------------
     */

    @Override
    public final void multiplyBy10(int k) {
        assert 0 <= k : "Violation of: 0 <= k";
        assert k < RADIX : "Violation of: k < 10";
        this.rep.add(k);

    }

    @Override
    public final int divideBy10() {
        int x = (int) this.rep.removeLast(this.rep.elementAt(-1));
        return x;
    }

    @Override
    public final boolean isZero() {
        boolean z = true;
        if (this.rep.length() > 1 || this.rep.elementAt(0) != 0) {
            z = false;
        }
        return z;
    }

}
