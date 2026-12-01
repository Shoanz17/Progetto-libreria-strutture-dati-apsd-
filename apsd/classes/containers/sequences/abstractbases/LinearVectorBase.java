package apsd.classes.containers.sequences.abstractbases;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Object: Abstract (static) linear vector base implementation. */
abstract public class LinearVectorBase<T extends LinearVectorBase<T, Data>, Data> extends VectorBase<T, Data> {
  // Must extend VectorBase.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // LinearVectorBase()
  protected LinearVectorBase() {
      super();
  }

  // LinearVectorBase(Natural inisize)
  protected LinearVectorBase(Natural inisize) {
      super(inisize);
  }

  // LinearVectorBase(TraversableContainer<?, Data> con)
  protected LinearVectorBase(TraversableContainer<?, Data> con) {
      super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

  // Realloc
  @Override
  public void Realloc(Natural newsize){
      if(newsize == null) throw new NullPointerException("Numero naturale non può essere null");

      Data[] oldarr = arr;
      ArrayAlloc(newsize);

      int min = (arr.length < oldarr.length) ? arr.length : oldarr.length;

      for(int i = 0; i < min; i++) {
          arr[i] = oldarr[i];
      }
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetAt
  @Override
  public Data GetAt(Natural pos) {
      return arr[(int) ExcIfOutOfBound(pos)];
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

  // SetAt
  @Override
  public void SetAt(Data dat, Natural pos) {
      arr[(int) ExcIfOutOfBound(pos)] = dat;
  }

}
