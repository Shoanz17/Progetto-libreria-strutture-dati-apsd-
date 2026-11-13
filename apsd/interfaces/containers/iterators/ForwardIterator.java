package apsd.interfaces.containers.iterators;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Predicate;

/** Interface: Iteratore in avanti. */
public interface ForwardIterator<Data> extends Iterator<Data> {
  // Must extend Iterator.

  /* ************************************************************************ */
  /* Specific member functions of ForwardIterator                             */
  /* ************************************************************************ */

  // Next
  default void Next() { DataNNext(); }

  default void Next(long step) {

      for(; step > 0; step--) { Next(); }

  }

  default void Next(Natural step) {

      if(step == null) throw new NullPointerException("Numero naturale non può essere null");

      Next(step.ToLong());

  }

  // DataNNext
  Data DataNNext();

  // ForEachForward
  default boolean ForEachForward(Predicate<Data> pred) {

      if(pred != null)
        while(IsValid())
            if(pred.Apply(DataNNext())) return true;

      return false;

  }



}
