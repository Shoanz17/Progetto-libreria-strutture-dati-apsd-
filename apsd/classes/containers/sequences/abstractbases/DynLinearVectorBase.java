package apsd.classes.containers.sequences.abstractbases;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;
// import apsd.interfaces.containers.sequences.DynVector;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.sequences.DynVector;

/** Object: Abstract dynamic linear vector base implementation. */
abstract public class DynLinearVectorBase<T extends DynLinearVectorBase<T, Data>, Data> extends LinearVectorBase<T, Data> implements DynVector<T, Data> {
  // Must extend LinearVectorBase.
  // Must implement DynVector.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected long size = 0L;
  protected long size = 0L;

  // DynLinearVectorBase()
  protected DynLinearVectorBase() {
      super();
  }

  // DynLinearVectorBase(Natural inicapacity)
  protected DynLinearVectorBase(Natural inicapacity) {
      super(inicapacity);
  }

  // DynLinearVectorBase(TraversableContainer<?, Data> con)
  protected DynLinearVectorBase(TraversableContainer<?, Data> con) {
      super(con);
      size = con.Size().ToLong();
  }

  /* ************************************************************************ */
  /* Specific member functions of DynLinearVectorBase                         */
  /* ************************************************************************ */

  // ArrayAlloc
  @Override
  protected void ArrayAlloc(Natural dim) {
      super.ArrayAlloc(dim);
      size = 0L;
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() {
      return Natural.Of(size);
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  public void Clear() {
      super.Clear();
  }

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

  // Realloc
  @Override
  public void Realloc(Natural newsize){
      if(newsize == null) throw new NullPointerException("Numero naturale non può essere null");

      int oldsize = (int) size;
      Data[] oldarr = arr;
      ArrayAlloc(newsize);

      int min = (arr.length < oldsize) ? arr.length : oldsize;

      for(int i = 0; i < min; i++) {
          arr[i] = oldarr[i];
      }

      size = min;
  }

  /* ************************************************************************ */
  /* Override specific member functions from ResizableContainer               */
  /* ************************************************************************ */

  // Expand
  @Override
  public void Expand(Natural dim) { //TODO non ho capito molto
      Grow(dim);
      size += dim.ToLong();
  }

  // Reduce
  @Override
  public void Reduce(Natural dim) {
      if(dim == null) throw new NullPointerException("Numero naturale non può essere null");
      if(dim.ToLong() > size) throw new ArithmeticException("La size non può essere negativa");

      size -= dim.ToLong();
      Shrink();
  }

}
