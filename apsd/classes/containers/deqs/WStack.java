package apsd.classes.containers.deqs;

import apsd.classes.containers.collections.concretecollections.VList;
import apsd.classes.utilities.Natural;
import apsd.interfaces.containers.base.TraversableContainer;
import apsd.interfaces.containers.collections.List;
import apsd.interfaces.containers.deqs.Stack;

// import apsd.classes.containers.collections.concretecollections.VList;
// import apsd.classes.utilities.Natural;
// import apsd.interfaces.containers.base.TraversableContainer;
// import apsd.interfaces.containers.collections.List;
// import apsd.interfaces.containers.deqs.Stack;

/** Object: Wrapper stack implementation. */
public class WStack<Data> implements Stack<WStack<Data>, Data> {
  // Must implement Stack.

  /* ************************************************************************ */
  /* Fields and constructors                                                  */
  /* ************************************************************************ */

  // protected final List<?, Data> lst;
  protected final List<?, Data> lst;

  // WStack()
  public WStack() {
    lst = new VList<>();
  }

  // WStack(List<?, Data> lst)
  public WStack(List<?, Data> lst) {
    this.lst = lst;
  }

  // WStack(TraversableContainer<?, Data> con)
  public WStack(TraversableContainer<?, Data> con) {
    lst = new VList<>(con);
  }

  // WStack(List<?, Data> lst, TraversableContainer<?, Data> con)
  public WStack(List<?, Data> lst, TraversableContainer<?, Data> con) {
    this.lst = lst;
    AllInserted(con);
  }

  /* ************************************************************************ */
  /* Override specific member functions from Container                        */
  /* ************************************************************************ */

  // Size
  @Override
  public Natural Size() {
    return lst.Size();
  }

  // Empty
  @Override
  public WStack<Data> Empty() {
    return new WStack<>();
  }

  /* ************************************************************************ */
  /* Override specific member functions from ClearableContainer               */
  /* ************************************************************************ */

  // Clear
  @Override
  public void Clear() {
    lst.Clear();
  }

  /* ************************************************************************ */
  /* Override specific member functions from Stack                            */
  /* ************************************************************************ */

  // Top
  @Override
  public Data Top() {
    return (lst.IsEmpty()) ? null : lst.GetFirst();
  }

  // Pop
  @Override
  public void Pop() {
    if(!lst.IsEmpty()) lst.RemoveFirst();
  }

  // TopNPop
  @Override
  public Data TopNPop() { //potrebbe essere semplicemente una chiamata a top e una chiamata a pop per non duplicare codice
    return (lst.IsEmpty()) ? null : lst.FirstNRemove();
  }

  // SwapTop
  @Override
  public void SwapTop(Data dat) { 
    if(lst.IsEmpty()) {
      if(dat != null) lst.InsertFirst(dat);

      return;
    }

    if(dat == null) lst.RemoveFirst();
      else lst.SetFirst(dat);
  }
  
  // TopNSwap
  @Override
  public Data TopNSwap(Data dat) {
    if(lst.IsEmpty()) {
      if(dat != null) lst.InsertFirst(dat);

      return null;
    }

    if(dat == null) return lst.FirstNRemove();

    return lst.GetNSetFirst(dat);
  }

  // Push
  @Override
  public void Push(Data dat) {
    lst.InsertFirst(dat);
  }
}
