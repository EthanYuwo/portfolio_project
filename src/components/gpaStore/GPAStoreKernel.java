package components.gpaStore;

import components.standard.Standard;

/**
 * gpaStore Kernel with primary methods.
 *
 */
public interface GPAStoreKernel extends Standard<GPAStore> {
      /**
       * Adds an element to the end of {@code this}.
       *
       * @param x
       *              the element to be added
       * @updates this
       * @requires x >= 0
       * @ensures {@code this = #this * <x>}
       */
      void add(double x);

      /**
       * Removes an element from {@code this}. Returns -1 if the element is not
       * in {@code this}.
       *
       * @param x
       *              the element to be removed
       * @return the removed element first in order. -1 if the element is not in
       *         {@code this}.
       * @updates {@code this}
       * @ensures |this| = |#this| - 1
       */
      double removeFirst(double x);

      /**
       * Removes an element from {@code this}.
       *
       * @param x
       *              the element to be removed
       * @return the removed element last in order. -1 if the element is not in
       *         {@code this}.
       * @updates {@code this}
       * @ensures |this| = |#this| - 1
       */
      double removeLast(double x);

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
