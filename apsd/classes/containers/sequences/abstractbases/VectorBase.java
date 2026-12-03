package apsd.classes.containers.sequences.abstractbases;

// import apsd.classes.utilities.MutableNatural;
// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;
// import apsd.interfaces.containers.iterators.MutableBackwardIterator;
// import apsd.interfaces.containers.iterators.MutableForwardIterator;
// import apsd.interfaces.containers.sequences.Vector;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.containers.sequences.Vector;

/** Object: Abstract vector base implementation. */
abstract public class VectorBase<T extends VectorBase<T, Data>, Data> implements Vector<T, Data> {
  // Must implement Vector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected Data[] arr = null;
  protected Data[] arr = null;

  // VectorBase()
  protected VectorBase() { // TODO: controllare se serve davvero protected

      ArrayAlloc(Natural.ZERO);

  }

  // VectorBase(Natural inisize)
  protected VectorBase(Natural inisize) {

      ArrayAlloc(inisize);

  }

  // VectorBase(TraversableContainer<?, Data> con)
  protected VectorBase(TraversableContainer<?, Data> con) {

      if(con == null) throw new NullPointerException("Il contenitore non esiste");

      ArrayAlloc(con.Size());

      con.FoldForward((dat, i) -> { arr[i] = dat; return i + 1;}, 0);

  }

  /* ************************************************************************ */
  /* Specific member functions of VectorBase                                  */
  /* ************************************************************************ */

  // ArrayAlloc
  protected void ArrayAlloc(Natural dim) {

      if(dim == null) throw new NullPointerException("Numero naturale non può essere null");

      arr = (Data[]) new Object[(int) dim.ToLong()];

  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  public void Clear(){

      ArrayAlloc(Natural.ZERO);

  }


  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */

  // Capacity
  @Override
  public Natural Capacity() {

      return Natural.Of(arr.length);

  }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // VectorFIterator
  protected class VectorFIterator implements MutableForwardIterator<Data> { //TODO chiedere di spiegare bene tutto questo e se la variabile cur va messa long o Natural

      protected long cur = 0L;

      @Override
      public Data DataNNext() {
          if(!IsValid()) throw new IndexOutOfBoundsException("Indice non valido");

          return GetAt(Natural.Of(cur++));
      }

      @Override
      public void SetCurrent(Data dat) {
          if(!IsValid()) throw new IndexOutOfBoundsException("Indice non valido");

          SetAt(dat, Natural.Of(cur));
      }

      @Override
      public boolean IsValid() { //TODO potrei usare IsInBound
          return cur >= 0 && cur < Size().ToLong();
          //return cur >= 0 && IsInBound(Natural.Of(cur));
      }

      @Override
      public void Reset() {
          cur = 0L;
      }

      @Override
      public Data GetCurrent() { //TODO 1) si può ritornare null se non è valid?? 2) si può utilizzare ExcIfOutOfBound
          if(!IsValid()) throw new IndexOutOfBoundsException("Indice non valido");

          return GetAt(Natural.Of(cur));
      }
  }

  // FIterator
  @Override
  public MutableForwardIterator<Data> FIterator() {
      return new VectorFIterator();
  }

  // VectorBIterator
  protected class VectorBIterator implements MutableBackwardIterator<Data> {

      protected long cur = Size().ToLong() - 1L; //TODO ricordarsi di controllare tutti i decrement perché quando è 0.Decrement crea erorri

      @Override
      public Data DataNPrev() {
          if(!IsValid()) throw new IndexOutOfBoundsException("Indice non valido");

          return GetAt(Natural.Of(cur--));
      }

      @Override
      public void SetCurrent(Data dat) {
          if(!IsValid()) throw new IndexOutOfBoundsException("Indice non valido");

          SetAt(dat, Natural.Of(cur));
      }

      @Override
      public boolean IsValid() {
          return cur >= 0 && cur < Size().ToLong();
          //return cur >= 0 && IsInBound(Natural.Of(cur));
      }

      @Override
      public void Reset() {
          cur = Size().ToLong() - 1L;

      }

      @Override
      public Data GetCurrent() {
          if(!IsValid()) throw new IndexOutOfBoundsException("Indice non valido");

          return GetAt(Natural.Of(cur));
      }
  }

  // BIterator
  @Override
  public MutableBackwardIterator<Data> BIterator() {
      return new VectorBIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetAt
  @Override
  abstract public Data GetAt(Natural pos);

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

  // SetAt
  @Override
  abstract public void SetAt(Data dat, Natural pos);

}
