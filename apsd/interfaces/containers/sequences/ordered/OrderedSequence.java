package apsd.interfaces.containers.sequences.ordered;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ordered.OrderedIterableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.sequences.Sequence;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.ordered.OrderedIterableContainer;
// import apsd.interfaces.containers.iterators.ForwardIterator;
// import apsd.interfaces.containers.sequences.Sequence;

/** Interface: Sequence & OrderedIterableContainer. */
public interface OrderedSequence<T extends OrderedSequence<T, Data>, Data extends Comparable<? super Data>> extends Sequence<T, Data>, OrderedIterableContainer<T, Data> {
  // Must extend Sequence and OrderedIterableContainer.
  // T must have a recursive bound.
  // Data must extend Comparable.

  /* ************************************************************************ */
  /* Specific member functions of OrderedSequence                             */
  /* ************************************************************************ */

  // SearchPredecessor
  default Natural SearchPredecessor(Data dat) {
    if(dat == null) return null;

    ForwardIterator<Data> itr = FIterator();
    long index = 0L;
    long predIndex = 0L;
    Data predDat = null;

    while(itr.IsValid()) {
      Data cur = itr.DataNNext();

      if(cur != null && cur.compareTo(dat) < 0){
        if(predDat == null || cur.compareTo(predDat) > 0) {

          predDat = cur;
          predIndex = index;

        }
      }
      index++;
    }

    return (predDat == null) ? null : Natural.Of(predIndex);
  }
  
  // SearchSuccessor
  default Natural SearchSuccessor(Data dat) {
    if(dat == null) return null;

    ForwardIterator<Data> itr = FIterator();
    long index = 0L;
    long succIndex = 0L;
    Data succDat = null;

    while(itr.IsValid()) {
      Data cur = itr.DataNNext();

      if(cur != null && cur.compareTo(dat) > 0){
        if(succDat == null || cur.compareTo(succDat) < 0) {

          succDat = cur;
          succIndex = index;

        }
      }
      index++;
    }

    return (succDat == null) ? null : Natural.Of(succIndex);
  }
}
