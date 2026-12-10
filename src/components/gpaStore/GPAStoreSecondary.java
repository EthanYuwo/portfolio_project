package components.gpaStore;

/**
 * Layered implementations of secondary methods for {@code GPAStoreKernel}.
 *
 */
public abstract class GPAStoreSecondary implements GPAStore {

    /**
     * Used when converting an int to a percent.
     */
    private final double percent = 0.01;

    @Override
    public final double average() {
        assert this.length() > 0;
        double average = 0;
        for (int i = 0; i < this.length(); i++) {
            average += this.elementAt(i);
        }
        return average / (this.length());
    }

    @Override
    public final double median() {
        assert this.length() > 0;

        GPAStore temp = this.newInstance();
        for (int i = 0; i < this.length(); i++) {
            temp.add(this.elementAt(i));
        }
        this.sort();

        double med = 0;
        int l = this.length();
        if (l % 2 == 0) {
            med = (this.elementAt(l / 2) + this.elementAt(l / 2 - 1)) / 2;
        } else {
            med = this.elementAt(l / 2);
        }
        this.transferFrom(temp);
        return med;
    }

    @Override
    public final void sort() {
        assert this.length() > 0;
        GPAStore temp = this.newInstance();
        while (this.length() > 0) {
            double m = this.min();
            temp.add(this.removeFirst(m));
        }
        this.transferFrom(temp);
    }

    @Override
    public final GPAStore topPercent(int i) {
        GPAStore g = this.newInstance();
        int target = (int) Math.floor(this.length() * this.percent * i);
        while (g.length() < target) {
            g.add(this.removeFirst(this.max()));
        }
        g.sort();
        return g;
    }

    @Override
    public final double max() {
        assert this.length() > 0;

        double m = this.elementAt(0);
        for (int i = 0; i < this.length(); i++) {
            if (this.elementAt(i) > m) {
                m = this.elementAt(i);
            }
        }
        return m;
    }

    @Override
    public final double min() {
        assert this.length() > 0;

        double m = this.elementAt(0);
        for (int i = 0; i < this.length(); i++) {
            if (this.elementAt(i) < m) {
                m = this.elementAt(i);
            }
        }
        return m;
    }

    /**
     * Check if contents of {@code this} equal contents of Object {@code o}.
     */
    @Override
    public final boolean equals(Object o) {
        boolean e = true;
        if (o.getClass() != this.getClass()) {
            e = false;
        } else {
            GPAStore g = (GPAStore) o;
            if (!(this.hashCode() == g.hashCode()
                    && this.length() == g.length())) {
                e = false;
            } else {
                for (int i = 0; i < this.length(); i++) {
                    if (e && this.elementAt(i) != g.elementAt(i)) {
                        e = false;
                    }
                }
            }
        }
        return e;
    }

    /**
     * Return the an integer hashcode of {@code this}.
     */
    @Override
    public int hashCode() {
        final int base = 31;
        int h = 0;
        for (int i = 0; i < this.length(); i++) {
            h += this.elementAt(i) * (i + 1) * (Math.pow(base, i));
        }
        return h;
    }

    /**
     * Return the string representation of {@code this}.
     */
    @Override
    public String toString() {
        String s = "(";
        if (this.length() > 0) {
            for (int i = 0; i < this.length() - 1; i++) {
                s = s.concat(String.valueOf(this.elementAt(i)) + ", ");
            }
            s = s.concat(
                    String.valueOf(this.elementAt(this.length() - 1)) + ")");
        } else {
            s = s.concat(")");
        }

        return s;
    }

}
