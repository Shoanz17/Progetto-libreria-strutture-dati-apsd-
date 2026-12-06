package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

// import apsd.classes.containers.sequences.Vector;
// import apsd.classes.utilities.Box;
// import apsd.classes.utilities.MutableNatural;
// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;
// import apsd.interfaces.containers.collections.Chain;
// import apsd.interfaces.containers.iterators.BackwardIterator;
// import apsd.interfaces.containers.iterators.ForwardIterator;
// import apsd.interfaces.containers.iterators.MutableBackwardIterator;
// import apsd.interfaces.containers.iterators.MutableForwardIterator;
// import apsd.interfaces.traits.Predicate;

/** Object: Abstract chain base implementation on linked-list. */
abstract public class LLChainBase<T extends LLChainBase<T, Data>, Data> implements Chain<T, Data> {
  // Must implement Chain.
  // T must have a recursive bound.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected final MutableNatural size = new MutableNatural();
  protected final MutableNatural size = new MutableNatural();

  // protected final Box<LLNode<Data>> headref = new Box<>();
  protected final Box<LLNode<Data>> headref = new Box<>();

  // protected final Box<LLNode<Data>> tailref = new Box<>();
  protected final Box<LLNode<Data>> tailref = new Box<>();

  // LLChainBase()
  protected LLChainBase() {
    size.Zero();
  }

  // LLChainBase(TraversableContainer<?, Data> con)
  protected LLChainBase(TraversableContainer<?, Data> con) {
    //TODO assicurati che Insert aggiorni size
    AllInserted(con);
  }

  /* ************************************************************************ */
  /* Specific member functions of LLChainBase                                 */
  /* ************************************************************************ */

  // ListFRefIterator
  protected class ListFRefIterator implements ForwardIterator<Box<LLNode<Data>>> {

    protected Box<LLNode<Data>> cur = headref;

    public ListFRefIterator() {}

    public ListFRefIterator(Box<LLNode<Data>> ref) {
      cur = ref;
    }

		@Override
		public boolean IsValid() {
      return !cur.IsNull();
		}

		@Override
		public void Reset() {
      cur = headref;
		}

		@Override
		public Box<LLNode<Data>> GetCurrent() {
      if(!IsValid()) throw new NullPointerException("Puntatore a null");
      
			return cur;
		}

		@Override
		public Box<LLNode<Data>> DataNNext() {
      if(!IsValid()) throw new NullPointerException("Puntatore a null"); //TODO potrebbero tutti essere illegalStateException

      Box<LLNode<Data>> box = cur;
      cur = cur.Get().GetNext();
      return box;
		}
	}

  // FRefIterator
  protected ForwardIterator<Box<LLNode<Data>>> FRefIterator() {
    return new ListFRefIterator();
  }

  // ListBRefIterator
  protected class ListBRefIterator implements BackwardIterator<Box<LLNode<Data>>> {

    protected long cur = -1L;
    protected Vector<Box<LLNode<Data>>> arr = null;

    public ListBRefIterator() {
      Reset();
    }

    public ListBRefIterator(ListBRefIterator ref) {
      cur = ref.cur;
      arr = new Vector<>(ref.arr);
    }

		@Override
		public boolean IsValid() {
			return cur >= 0 && cur <= Size().ToLong() - 1L;
		}

		@Override
		public void Reset() {
      cur = -1L;

      if(Size().IsZero()) {
        arr = null;

        return;
      }

      arr = new Vector<>(Size());
      ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
      while(itr.IsValid()) {

        arr.SetAt(itr.DataNNext(), Natural.Of(++cur));

      }
		}

		@Override
		public Box<LLNode<Data>> GetCurrent() {
      if(!IsValid()) throw new NullPointerException("Puntatore a null");
      
			return arr.GetAt(Natural.Of(cur));
		}

		@Override
		public Box<LLNode<Data>> DataNPrev() {
      if(!IsValid()) throw new NullPointerException("Puntatore a null");

			return arr.GetAt(Natural.Of(cur--));
		}
  }

  // BRefIterator
  protected BackwardIterator<Box<LLNode<Data>>> BRefIterator() {
    return new ListBRefIterator();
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
    size.Zero();
    headref.Set(null);
    tailref.Set(null);
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableContainer               */
  /* ************************************************************************ */

  // Remove

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // ListFIterator
  // FIterator
  // ListBIterator
  // BIterator

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetFirst
  // GetLast
  // SubSequence

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */

  // AtNRemove
  // FirstNRemove
  // LastNRemove

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

  // Filter

}
