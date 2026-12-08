package apsd.classes.containers.collections.concretecollections;

import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
import apsd.classes.containers.collections.concretecollections.bases.LLNode;
import apsd.classes.utilities.Box;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.iterators.ForwardIterator;
import apsd.interfaces.containers.iterators.MutableBackwardIterator;
import apsd.interfaces.containers.iterators.MutableForwardIterator;

// import apsd.classes.containers.collections.concretecollections.bases.LLChainBase;
// import apsd.classes.containers.collections.concretecollections.bases.LLNode;
// import apsd.classes.utilities.Box;
// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;
// import apsd.interfaces.containers.collections.List;
// import apsd.interfaces.containers.iterators.ForwardIterator;
// import apsd.interfaces.containers.iterators.MutableBackwardIterator;
// import apsd.interfaces.containers.iterators.MutableForwardIterator;

/** Object: Concrete list implementation on linked-list. */
public class LLList<Data> extends LLChainBase<LLList<Data>, Data> implements List<LLList<Data>, Data> {
  // Must extend LLChainBase.
  // Must implement List.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // LLList()
  public LLList() {
    super();
  }

  // LLList(TraversableContainer<?, Data> con)
  public LLList(TraversableContainer<?, Data> con) {
    super(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Empty
  @Override
  public LLList<Data> Empty() {
    return new LLList<>();
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableIterableContainer         */
  /* ************************************************************************ */

  // FIterator
  @Override
  public MutableForwardIterator<Data> FIterator() {
    return new ListFIterator();
  }

  // BIterator
  @Override
  public MutableBackwardIterator<Data> BIterator() {
    return new ListBIterator();
  }

  /* ************************************************************************ */
  /* Override specific member functions from MutableSequence                  */
  /* ************************************************************************ */

  // SetAt
  @Override
  public void SetAt(Data dat, Natural pos) {
    if(dat == null) return;

    List.super.SetAt(dat, pos);
  }

  // SetFirst
  @Override
  public void SetFirst(Data dat) {
    if(dat == null) return;
    if(headref.IsNull()) throw new IndexOutOfBoundsException("Lista vuota");

    headref.Get().Set(dat);
  }

  // SetLast
  @Override
  public void SetLast(Data dat) {
    if(dat == null) return;
    if(tailref.IsNull()) throw new IndexOutOfBoundsException("Lista vuota");

    tailref.Get().Set(dat);
  }

  /* ************************************************************************ */
  /* Override specific member functions from InsertableAtSequence             */
  /* ************************************************************************ */

  // InsertAt
  @Override
  public void InsertAt(Data dat, Natural pos) {
    if(dat == null) return;
    if(pos == null) throw new NullPointerException("Numero naturale non può essere null");
    
    if(pos.compareTo(Natural.Of(size)) > 0) throw new IndexOutOfBoundsException("Posizione scelta è fuori dal range");

    if(pos.IsZero()) InsertFirst(dat);
      else if(pos.compareTo(Natural.Of(size)) == 0) InsertLast(dat);
        else {
          ForwardIterator<Box<LLNode<Data>>> itr = FRefIterator();
          itr.Next(pos.ToLong());

          Box<LLNode<Data>> cur = itr.GetCurrent();
          cur.Set(new LLNode<>(dat, cur.Get()));

          size.Increment();
        }
  }

  // InsertFirst
  @Override
  public void InsertFirst(Data dat) {
    if(dat == null) return;

    LLNode<Data> newNode = new LLNode<>(dat, headref.Get());

    headref.Set(newNode);
    if(tailref.IsNull()) tailref.Set(newNode);

    size.Increment();
  }

  // InsertLast
  @Override
  public void InsertLast(Data dat) {
    if(dat == null) return;

    LLNode<Data> newNode = new LLNode<>(dat, null);

    if(tailref.IsNull()) headref.Set(newNode);
      else tailref.Get().SetNext(newNode);

    tailref.Set(newNode);
    size.Increment();
  }
}
