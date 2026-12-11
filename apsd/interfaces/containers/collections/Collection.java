package apsd.interfaces.containers.collections;

import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.*;
import apsd.interfaces.traits.Predicate;

public interface Collection<T extends Collection<T, Data>, Data> extends ClearableContainer<T>, InsertableContainer<T, Data>, RemovableContainer<T, Data>, IterableContainer<T, Data> {
  // Must extend ClearableContainer, InsertableContainer, RemovableContainer, and IterableContainer.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Specific member functions of Collection                                  */
  /* ************************************************************************ */

  // InsertIfAbsent
  default boolean InsertIfAbsent(Data dat) {
      return dat != null && !Exists(dat) && Insert(dat);
  }

  // RemoveOccurrences
  default void RemoveOccurrences(Data dat) {

      if(dat != null) Filter(cur -> !dat.equals(cur));

  }

  // Filter
  default boolean Filter(Predicate<Data> fun) {
      boolean flag = false;

      if(fun != null) while(TraverseForward(dat ->
              !fun.Apply(dat) && Remove(dat)
      )) {
          flag = true;
      }

      return flag;
  }

  // Union
  default void Union(Collection<?, Data> col) { //TODO ricontrollare per l'empty e per tutti gli altri metodi

      if(col != null && col != this) AllInserted(col);

  }

  // Difference
  default void Difference(Collection<?, Data> col) {
      if(col == null) return;
      if(col == this) {
          Clear();
          return;
      }

      AllRemoved(col);

  }

  // Intersection
  default void Intersection(Collection<?, Data> col) {
      if(col == null || col == this) return;  

      Filter(dat ->
              Multiplicity(dat).compareTo(col.Multiplicity(dat)) <= 0
      );
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  default void Clear() {

      Filter(dat -> false);

  }

}
