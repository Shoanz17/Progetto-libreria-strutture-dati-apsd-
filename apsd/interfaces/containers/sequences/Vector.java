package apsd.interfaces.containers.sequences;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.IterableContainer;
import apsd.interfaces.containers.base.ReallocableContainer;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.ForwardIterator;

public interface Vector<T extends Vector<T, Data>, Data> extends ReallocableContainer<T>, MutableSequence<T, Data> {
  // Must extend ReallocableContainer and MutableSequence.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */

  // ShiftLeft
  default void ShiftLeft(Natural pos) {
      ShiftLeft(pos, Natural.ONE);
  }

  default void ShiftLeft(Natural pos, Natural num) {
      ShiftLeft(pos, Size(), num);
  }

  default void ShiftLeft(Natural srt, Natural end, Natural num) {

      if(srt == null || end == null || num == null) throw new NullPointerException("Numero naturale non può essere null");

      if(num.IsNotZero() && srt.compareTo(end) < 0 && end.compareTo(Size()) <= 0) {
          long longStart = srt.ToLong();
          long longEnd = end.ToLong();
          long len = num.ToLong();

          long wrt = longStart - len;

          if(wrt < 0) wrt = 0;

          long rdr = wrt + len;
          for(; rdr < longEnd; rdr++, wrt++) {

              SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));

          }
          for(; wrt < longEnd; wrt++) {

              SetAt(null, Natural.Of(wrt));

          }
      }
  }

  // ShiftFirstLeft
  default void ShiftFirstLeft() {
      ShiftLeft(Natural.ZERO);
  }

  // ShiftLastLeft
  default void ShiftLastLeft() {
      ShiftLeft( IsEmpty() ? Natural.ZERO : Size().Decrement() );
  }

  // ShiftRight
  default void ShiftRight(Natural pos) {
      ShiftRight(pos, Natural.ONE);
  }

  default void ShiftRight(Natural pos, Natural num) {
      ShiftRight(pos, Size(), num);
  }

  default void ShiftRight(Natural srt, Natural end, Natural num) { //TODO 1) perché fare tanti giri con Natural e long invece di usare MutableNatural
      // TODO 2) dopo aver fatto size controlla se è più efficiente storare una variabile o chiamare la funzione ogni volta

      if(srt == null || end == null || num == null) throw new NullPointerException("Numero naturale non può essere null");

      if(num.IsNotZero() && srt.compareTo(end) < 0 && end.compareTo(Size()) <= 0) {
          long longStart = srt.ToLong();
          long longEnd = end.ToLong();
          long len = num.ToLong();

          long wrt = longEnd + len - 1;

          if(wrt >= Size().ToLong()) wrt = Size().Decrement().ToLong();

          long rdr = wrt - len;
          for(; rdr >= longStart; rdr--, wrt--) {

              SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));

          }
          for(; wrt >= longStart; wrt--) {

              SetAt(null, Natural.Of(wrt));

          }
      }
  }

  // ShiftFirstRight
  default void ShiftFirstRight() {
      ShiftRight(Natural.ZERO);
  }

  // ShiftLastRight
  default void ShiftLastRight() {
      ShiftRight( IsEmpty() ? Natural.ZERO : Size().Decrement() );
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  default Natural Size() { //TODO chiedere al prof
      return ReallocableContainer.super.Size();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // SubSequence
  @Override
  default T SubSequence(Natural from, Natural to) { //TODO ho copiato da subsequence di insertableAtSequence ma penso sia sbagliato
      if(from == null || to == null) throw new NullPointerException("Numeoro naturale non può essere null");

      long longFrom = from.ToLong(), longTo = to.ToLong();

      T sub = Empty();

      if(longFrom <= longTo && longTo < Size().ToLong()) {
          sub.Realloc(Natural.Of(longTo - longFrom + 1)); //realloca della grandezza che mi serve
          int rdr = (int) longFrom, wrt = 0;

          while(rdr <= longTo) {
              sub.SetAt(GetAt(Natural.Of(rdr)), Natural.Of(wrt));

              rdr++;
              wrt++;
          }
      }

      return sub;

  }


}
