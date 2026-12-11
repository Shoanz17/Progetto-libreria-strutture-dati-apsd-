package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.ResizableContainer;

public interface DynVector<T extends DynVector<T, Data>, Data> extends ResizableContainer<T>, InsertableAtSequence<T, Data>, RemovableAtSequence<T, Data>, Vector<T, Data> {
  // Must extend ResizableContainer, InsertableAtSequence, RemovableAtSequence, and Vector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */

  // InsertAt
  @Override
  default void InsertAt(Data dat, Natural pos) {
      if(pos == null || pos.compareTo(Size()) > 0) throw new IndexOutOfBoundsException("Indice inserito è fuori dal limite");      

      Expand();
      ShiftRight(pos);
      SetAt(dat, pos);
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

  // AtNRemove
  @Override
  default Data AtNRemove(Natural pos) {
      ExcIfOutOfBound(pos);

      Data dat = GetAt(pos);
      ShiftLeft(pos.Increment());
      Reduce(Natural.ONE);
      return dat;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  Natural Size();

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // SubSequence
  @Override
  default T SubSequence(Natural from, Natural to) {
      T sub = Empty();
      if (!IsInBound(from) || !IsInBound(to)) return sub;

      long longFrom = from.ToLong();
      long longTo = to.ToLong();

      while (longFrom <= longTo) {
          sub.InsertLast(GetAt(Natural.Of(longFrom)));
          longFrom++;
      }

      return sub;
  }
}
