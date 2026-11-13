package apsd.interfaces.containers.base;

import apsd.classes.utilities.Natural;

/** Interface: ReallocableContainer che è espandibile e riducibile. */
public interface ResizableContainer<T extends ResizableContainer<T>> extends ReallocableContainer<T> {
  // T must have a recursive bound.
  // Must extend ReallocableContainer.

  /* ************************************************************************ */
  /* Specific member functions of ResizableContainer                          */
  /* ************************************************************************ */

  double THRESHOLD_FACTOR = 2.0; // Must be strictly greater than 1.

  // Expand
  void Expand(Natural dim);

  default void Expand() {
    Expand(Natural.ONE);
  }

  // Reduce
  void Reduce(Natural dim);

  default void Reduce() {
    Reduce(Natural.ONE);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  Natural Size();

  /* ************************************************************************ */
  /* Override specific member functions from ReallocableContainer             */
  /* ************************************************************************ */

  // Grow
  @Override
  default void Grow(Natural dim){   //TODO ho cambiato e messo > invece di >=

    if(dim == null) throw new NullPointerException("Numero naturale non può essere null");
    if(Capacity().ToLong() == Long.MAX_VALUE) throw new ArithmeticException("Overflaw: la capacity ha superato il tetto massimo"); //verifico che la capacity non superi il valore massimo per sicurezza

    if(Size().ToLong() + dim.ToLong() > Capacity().ToLong()) ReallocableContainer.super.Grow(dim);

  }

  // Shrink
  @Override
  default void Shrink(){

    if((long) (Size().ToLong() * THRESHOLD_FACTOR * SHRINK_FACTOR) <= Capacity().ToLong()) ReallocableContainer.super.Shrink();

  }

}
