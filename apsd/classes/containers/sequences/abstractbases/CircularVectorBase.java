package apsd.classes.containers.sequences.abstractbases;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;

/** Object: Abstract (static) circular vector base implementation. */
abstract public class CircularVectorBase<T extends CircularVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
  // Must extend VectorBase.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected long start = 0L;
  protected long start = 0L;

  // CircularVectorBase()
  protected CircularVectorBase() {
      super();
  }

  // CircularVectorBase(Natural inisize)
  protected CircularVectorBase(Natural inisize) {
      super(inisize);
  }

  // CircularVectorBase(TraversableContainer<?, Data> con)
  protected CircularVectorBase(TraversableContainer<?, Data> con) {
      super(con);
  }

  /* ************************************************************************ */
  /* Specific member functions of CircularVectorBase                          */
  /* ************************************************************************ */

  // ArrayAlloc
  @Override
  protected void ArrayAlloc(Natural dim) {
      super.ArrayAlloc(dim);
      start = 0L;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

  // Realloc
  @Override
  public void Realloc(Natural newsize){
      if(newsize == null) throw new NullPointerException("Numero naturale non può essere null");

      Data[] oldarr = arr;
      long oldstart = start;
      ArrayAlloc(newsize);

      int min = Math.min(arr.length, oldarr.length);

      for(int i = 0; i < min; i++) {
          arr[i] = oldarr[(int) ((oldstart + i) % oldarr.length)];
      }
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetAt
  @Override
  public Data GetAt(Natural pos) {

      return arr[(int) ((start + ExcIfOutOfBound(pos)) % Capacity().ToLong())];

  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

  // SetAt
  @Override
  public void SetAt(Data dat, Natural pos) {

      arr[(int) ((start + ExcIfOutOfBound(pos)) % Capacity().ToLong())] = dat;

  }

  /* ************************************************************************ */
  /* Specific member functions of Vector                                      */
  /* ************************************************************************ */

  // ShiftLeft
  @Override
  public void ShiftLeft(Natural pos, Natural num) {
      if(pos == null || num == null) throw new NullPointerException("Numero naturale non può essere null");

      if(num.IsZero()) return;

      long longPos = pos.ToLong();
      long longNum = num.ToLong();
      long longSize = Size().ToLong();
      long longCapacity = Capacity().ToLong();

      //Casi limite gestiti da super                    caso in cui conviene chiamare super perché la parte sinistra è più grande della destra
      if(longPos >= longSize || longNum >= longSize || (longPos > longNum && longNum >= longSize - longPos)) {
          super.ShiftLeft(pos, num);
          return;
      }

      //CircularShiftLeft, sposto verso destra [0, count-1] partendo dalla fine
      long count = (0L >= longPos - longNum) ? 0L : longPos - longNum;
      long newStart = (start + longNum) % longCapacity;
      long rdr = (start + count - 1 + longCapacity) % longCapacity;
      long wrt = (newStart + count - 1 + longCapacity) % longCapacity;

      for (long i = 0; i < count; i++) {
          arr[(int) wrt] = arr[(int) rdr];
          rdr = (rdr - 1 + longCapacity) % longCapacity;
          wrt = (wrt - 1 + longCapacity) % longCapacity;
      }

      start = newStart;

      //Calcolo le posizioni null
      long nullPos = (start + longSize - longNum) % longCapacity;
      for (long i = 0; i < longNum; i++) {
          arr[(int) nullPos] = null;
          nullPos = (nullPos + 1) % longCapacity;
      }
  }

  // ShiftRight
  @Override
  public void ShiftRight(Natural pos, Natural num) {
      if(pos == null || num == null) throw new NullPointerException("Numero naturale non può essere null");

      if(num.IsZero()) return;

      long longPos = pos.ToLong();
      long longNum = num.ToLong();
      long longSize = Size().ToLong();
      long longCapacity = Capacity().ToLong();

      //Casi limite gestiti da super                             caso in cui conviene chiamare super perché la parte destra è più grande della sinistra
      if(longPos >= longSize || longNum >= longSize - longPos || longPos >= longSize - longPos - longNum) {
          super.ShiftRight(pos, num);
          return;
      }

      //CircularShiftRight, sposto verso sinistra [0, pos-1]
      long newStart = (start - longNum + longCapacity) % longCapacity;
      long rdr = start;
      long wrt = newStart;

      for (long i = 0; i < longPos; i++) {
          arr[(int) wrt] = arr[(int) rdr];
          rdr = (rdr + 1) % longCapacity;
          wrt = (wrt + 1) % longCapacity;
      }

      //Ora writer sa già dove mettere i null
      while (wrt != rdr) {
          arr[(int) wrt] = null;
          wrt = (wrt + 1) % longCapacity;
      }

      start = newStart;
  }
}
