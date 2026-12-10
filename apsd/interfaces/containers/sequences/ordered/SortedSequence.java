package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.SortedIterableContainer;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.ordered.SortedIterableContainer;

/** Interface: OrderedSequence & SortedIterableContainer. */
public interface SortedSequence<T extends SortedSequence<T, Data>, Data extends Comparable<? super Data>> extends OrderedSequence<T, Data>, SortedIterableContainer<T, Data> {
  // Must extend OrderedSequence and SortedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Override specific member functions from MembershipContainer              */
  /* ************************************************************************ */

  // Exists
  @Override
  default boolean Exists(Data dat) {
    return Search(dat) != null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedContainer                 */
  /* ************************************************************************ */

  // Min
  @Override
  default Data Min() {
    return (IsEmpty()) ? null : GetFirst();
  }
  
  // Max
  @Override
  default Data Max() {
    return (IsEmpty()) ? null : GetLast();
  }

  // Predecessor
  @Override
  default Data Predecessor(Data dat) {
    Natural pos = SearchPredecessor(dat);

    return (pos != null) ? GetAt(pos) : null;
  }

  // Successor
  @Override
  default Data Successor(Data dat) {
    Natural pos = SearchSuccessor(dat);

    return (pos != null) ? GetAt(pos) : null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // Search
  @Override
  default Natural Search(Data dat) {
    if(dat == null) return null;

    long left = 0L;
    long right = Size().ToLong();

    while(left < right) {
      long mid = (left + (right - left) / 2L);

      Data cur = GetAt(Natural.Of(mid));
      int cmp = cur.compareTo(dat);

      if(cmp > 0) right = mid;
        else if(cmp < 0) left = mid + 1L;
          else return Natural.Of(mid);

    }

    return null;
  }

  /* ************************************************************************ */
  /* Override specific member functions from OrderedSequence                  */
  /* ************************************************************************ */

  // SearchPredecessor
  @Override
  default Natural SearchPredecessor(Data dat) {
    if(dat == null) return null;

    long left = 0L;
    long right = Size().ToLong();
    long pred = -1L;

    while(left < right) {
      long mid = left + (right - left) / 2L;
      Data cur = GetAt(Natural.Of(mid));

      if(cur.compareTo(dat) < 0) {
        
        pred = mid;
        left = mid + 1L;

      } else right = mid;
    }

    return (pred < 0L) ? null : Natural.Of(pred);
  }

  // SearchSuccessor
  @Override
  default Natural SearchSuccessor(Data dat) {
    if(dat == null) return null;

    long left = 0L;
    long right = Size().ToLong();
    long succ = -1L;

    while(left < right) {
      long mid = left + (right - left) / 2L;
      Data cur = GetAt(Natural.Of(mid));

      if(cur.compareTo(dat) > 0) {

        succ = mid;
        right = mid;

      } else left = mid + 1L;
    }

    return (succ < 0L) ? null : Natural.Of(succ);
  }

}
