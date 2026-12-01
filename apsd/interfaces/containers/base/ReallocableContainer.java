package apsd.interfaces.containers.base;

// import apsd.classes.utilities.Natural;
// import apsd.interfaces.traits.Reallocable;

import apsd.classes.utilities.Natural;
import apsd.interfaces.traits.Reallocable;

/** Interface: ClearableContainer che è anche Reallocable. */
public interface ReallocableContainer<T extends ReallocableContainer<T>> extends Reallocable, ClearableContainer<T> {
  // Must extend ClearableContainer and Reallocable.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of ReallocableContainer                        */
  /* ************************************************************************ */

  double GROW_FACTOR = 2.0; // Must be strictly greater than 1.
  double SHRINK_FACTOR = 2.0; // Must be strictly greater than 1.

  // Capacity
  Natural Capacity();

  // Grow
  default void Grow(){

    Grow(Natural.ONE);

  }

  // Grow
  default void Grow(Natural dim) {

    if(dim == null) throw new NullPointerException("Numero naturale non può essere null");
    this.Realloc(Natural.Of((long) (GROW_FACTOR * (Capacity().ToLong() + dim.ToLong()))));

  }

  // Shrink
  default void Shrink() {

    this.Realloc(Natural.Of( (long) (Capacity().ToLong() / SHRINK_FACTOR)));

  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  default Natural Size() {
    return Capacity();
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  default void Clear(){
    Realloc(Natural.ZERO);
  }
}
