package apsd.classes.containers.collections.concretecollections.bases;

import apsd.classes.containers.sequences.Vector;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.MutableNatural;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.Chain;
import apsd.interfaces.containers.iterators.BackwardIterator;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;
import apsd.interfaces.traits.Predicate;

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

    public ListFRefIterator(Box<LLNode<Data>> ref) { //TODO forse inutile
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
      arr = (ref.arr != null) ? new Vector<>(ref.arr) : null;
    }

		@Override
		public boolean IsValid() {
			return cur >= 0 && cur < Size().ToLong();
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
  @Override
  public boolean Remove(Data dat) {
    if(dat == null) return false;

    final Box<LLNode<Data>> prev = new Box<>();
    return FRefIterator().ForEachForward(box -> {
      LLNode<Data> node = box.Get();

      if(node.Get().equals(dat)) {

        //Riga in cui effettivamente rimuovo, cambio il contenuto della box corrente con il nodo da eliminare
        //mettendoci dentro il nodo successivo che porterà con se anche il next
        box.Set(node.GetNext().Get());

        if(tailref.Get() == node) tailref.Set(prev.Get());

        size.Decrement();
        return true;
      }

      prev.Set(node);
      return false;
    });
  }

  /* ************************************************************************ */
  /* Override specific member functions from IterableContainer                */
  /* ************************************************************************ */

  // ListFIterator
  protected class ListFIterator implements MutableForwardIterator<Data> { // TODO forse Mutable

    protected final ForwardIterator<Box<LLNode<Data>>> itr;

    public ListFIterator() {
      itr = FRefIterator();
    }

    public ListFIterator(ListFIterator itr1) { //TODO potrebbe non servire
      itr = itr1.itr;
    }

		@Override
		public boolean IsValid() {
			return itr.IsValid();
		}

		@Override
		public void Reset() {
      itr.Reset();
		}

		@Override
		public Data GetCurrent() {
			return itr.GetCurrent().Get().Get();
		}

		@Override
		public Data DataNNext() {
			return itr.DataNNext().Get().Get();
		}

		@Override
		public void SetCurrent(Data dat) {
      if(dat == null) throw new NullPointerException("Dato non può essere null");

      itr.GetCurrent().Get().Set(dat);
		}
  }

  // FIterator
  @Override
  public ForwardIterator<Data> FIterator() {
    return new ListFIterator();
  }

  // ListBIterator
  protected class ListBIterator implements MutableBackwardIterator<Data> { // TODO forse Mutable

    protected final BackwardIterator<Box<LLNode<Data>>> itr;

    public ListBIterator() {
      itr = BRefIterator();
    }

    public ListBIterator(ListBIterator itr1) { 
      itr = itr1.itr;
    }

    @Override
    public boolean IsValid() {
      return itr.IsValid();
    }

    @Override
    public void Reset() {
      itr.Reset();
    }

    @Override
    public Data GetCurrent() {
      return itr.GetCurrent().Get().Get();
    }

    @Override
    public Data DataNPrev() {
      return itr.DataNPrev().Get().Get();
    }

  	@Override
  	public void SetCurrent(Data dat) {
      if(dat == null) throw new NullPointerException("Dato non può essere null");

      itr.GetCurrent().Get().Set(dat);
  	}
  }

  // BIterator
  @Override
  public BackwardIterator<Data> BIterator() {
    return new ListBIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Sequence                         */
  /* ************************************************************************ */

  // GetFirst
  @Override
  public Data GetFirst() {
    ExcIfOutOfBound(Natural.ZERO);

    return headref.Get().Get();
  }

  // GetLast
  @Override
  public Data GetLast() {
    ExcIfOutOfBound(Natural.ZERO);

    return tailref.Get().Get();
  }

  // SubSequence
  @Override
  public T SubSequence(Natural from, Natural to) {
    T sub = Empty();
    if (!IsInBound(from) || !IsInBound(to)) return sub;

    long longFrom = from.ToLong();
    long longTo = to.ToLong();

    if(longFrom <= longTo) {
      final Box<Long> index = new Box<>(0L);

      TraverseForward(dat -> {
        long i = index.Get();

        if(i > longTo) return true;
        if(i >= longFrom) sub.Insert(dat);

        index.Set(i + 1);
        return false;
      });
    }

    return sub;
  }

  /* ************************************************************************ */
  /* Override specific member functions from RemovableAtSequence              */
  /* ************************************************************************ */
  
  // AtNRemove
  @Override
  public Data AtNRemove(Natural pos) {
    long index = ExcIfOutOfBound(pos);

    if(index == 0L) return FirstNRemove();
    if(index == Size().ToLong() - 1L) return LastNRemove();

    ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
    itr.Next(index);

    Box<LLNode<Data>> box = itr.GetCurrent();
    Data dat = box.Get().Get();

    box.Set(box.Get().GetNext().Get());
    size.Decrement();

    return dat;
  }

  // FirstNRemove
  @Override
  public Data FirstNRemove() {
    ExcIfOutOfBound(Natural.ZERO);

    LLNode<Data> node = headref.Get();

    if(size.IsOne()) {

      headref.Set(null);
      tailref.Set(null);

    } else headref.Set(node.GetNext().Get());

    size.Decrement();
    return node.Get();
  }

  //RemoveFirst
  @Override
  public void RemoveFirst() {
    FirstNRemove();
  }

  // LastNRemove
  @Override
  public Data LastNRemove() {
    ExcIfOutOfBound(Natural.ZERO);
    if(size.IsOne()) return FirstNRemove();

    BackwardIterator<Box<LLNode<Data>>> itr = BRefIterator();
    Box<LLNode<Data>> lastBox = itr.DataNPrev();
    Data dat = lastBox.Get().Get();

    lastBox.Set(null);
    tailref.Set(itr.GetCurrent().Get());

    size.Decrement();
    return dat;
  }

  //RemoveLast
  @Override
  public void RemoveLast() {
    LastNRemove();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Collection                       */
  /* ************************************************************************ */

  // Filter
  @Override
  public boolean Filter(Predicate<Data> fun) {
    if(fun == null) return false;

    long oldsize = size.ToLong();
    ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
    LLNode<Data> prev = null;

    while(itr.IsValid()) {
      Box<LLNode<Data>> cur = itr.GetCurrent();
      LLNode<Data> node = cur.Get();

      if(!fun.Apply(node.Get())) {
        cur.Set(node.GetNext().Get());
        size.Decrement();

        if(tailref.Get() == node) tailref.Set(prev);

      } else {
        prev = node;
        itr.Next();
      }
    }

    return oldsize != size.ToLong();
  }

}
