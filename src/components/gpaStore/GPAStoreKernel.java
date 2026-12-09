package components.gpaStore;

import components.standard.Standard;

/**
 * gpa Store Kernel.
 *
 */
public interface GPAStoreKernel extends Standard<GPAStore> {
      /**
       * Adds an element to {@code this}.
       *
       * @param x
       *              the element to be added
       * @updates this
       * @requires x >= 0
       * @ensures {@code this = #this * <x>}
       */
      void add(double x);

      /**
       * Removes an element from {@code this}.
       *
       * @param x
       *              the element to be removed
       * @return the removed element. -1 if the element is not in this.
       * @updates this
       * @ensures |this| = |#this| - 1
       */
      double remove(double x);

      /**
       * Returns the element at a given index. If i < 0, return the element at
       * index |this| + i.
       *
       * @param i
       *              index
       * @return the element at index i.
       * @requires {@code this /= <>} and -|this| < i < |this|
       */
      double elementAt(int i);

      /**
       * Reports the length of {@code this}.
       *
       * @return the length
       * @ensures length = |this|
       */
      int length();
}
