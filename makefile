# Compiler and JUnit bundled with the assignment
JavaC  = javac
JavaVM = java
JUnitC = ./zapsdtest/zjunit/junit-platform-console-standalone-1.12.1.jar
JUnitL = ./zapsdtest/zjunit/*

APSDSrc = $(shell find apsd -name "*.java")
TestSrc = $(shell find zapsdtest -name "*.java")
SupportSrc = $(shell find apsd/classes/utilities apsd/interfaces/traits -name "*.java")

.PHONY: all support main run test clean runtest runtestsimp runtestseq \
	runtestdeq runtestcol runtestfull runtestfullseq runtestfulldeq \
	runtestfullcol runtestfullccol runtestfullacol runtestexer \
	vectortest runvector dynvectortest rundynvector

all: main

support:
	$(JavaC) -cp . $(SupportSrc)

main:
	$(JavaC) -Xlint:unchecked -cp . $(APSDSrc) Main.java

run: main
	$(JavaVM) -cp . Main

test:
	$(JavaC) -Xlint:unchecked -cp .:$(JUnitL) $(APSDSrc) $(TestSrc)

clean:
	clear; find . -name "*.class" -type f -exec rm -v {} \;

runtest: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --scan-class-path

runtestsimp: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.simpletest

runtestseq: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.simpletest.apsd.classes.containers.sequences

runtestdeq: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.simpletest.apsd.classes.containers.deqs

runtestcol: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.simpletest.apsd.classes.containers.collections

runtestfull: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.fulltest

runtestfullseq: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.fulltest.apsd.classes.containers.sequences

runtestfulldeq: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.fulltest.apsd.classes.containers.deqs

runtestfullcol: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.fulltest.apsd.classes.containers.collections

runtestfullccol: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.fulltest.apsd.classes.containers.collections.concretecollections

runtestfullacol: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.fulltest.apsd.classes.containers.collections.abstractcollections

runtestexer: test
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.simpletest.apsd.classes.exercises

VECTOR_SRC = \
apsd/classes/utilities/Box.java \
apsd/classes/utilities/MutableNatural.java \
apsd/classes/utilities/Natural.java \
apsd/interfaces/traits/Accumulator.java \
apsd/interfaces/traits/Clearable.java \
apsd/interfaces/traits/MutableReference.java \
apsd/interfaces/traits/Predicate.java \
apsd/interfaces/traits/Reallocable.java \
apsd/interfaces/traits/Reference.java \
apsd/interfaces/containers/iterators/Iterator.java \
apsd/interfaces/containers/iterators/MutableIterator.java \
apsd/interfaces/containers/iterators/ForwardIterator.java \
apsd/interfaces/containers/iterators/BackwardIterator.java \
apsd/interfaces/containers/iterators/MutableForwardIterator.java \
apsd/interfaces/containers/iterators/MutableBackwardIterator.java \
apsd/interfaces/containers/base/Container.java \
apsd/interfaces/containers/base/ClearableContainer.java \
apsd/interfaces/containers/base/TraversableContainer.java \
apsd/interfaces/containers/base/IterableContainer.java \
apsd/interfaces/containers/base/MutableIterableContainer.java \
apsd/interfaces/containers/base/MembershipContainer.java \
apsd/interfaces/containers/base/InsertableContainer.java \
apsd/interfaces/containers/base/RemovableContainer.java \
apsd/interfaces/containers/base/ReallocableContainer.java \
apsd/interfaces/containers/base/ResizableContainer.java \
apsd/interfaces/containers/sequences/Sequence.java \
apsd/interfaces/containers/sequences/MutableSequence.java \
apsd/interfaces/containers/sequences/Vector.java \
apsd/classes/containers/sequences/abstractbases/VectorBase.java \
apsd/classes/containers/sequences/abstractbases/LinearVectorBase.java \
apsd/classes/containers/sequences/Vector.java \
zapsdtest/testframework/containers/ContainerBaseTest.java \
zapsdtest/testframework/containers/base/ContainerTest.java \
zapsdtest/testframework/containers/base/ClearableContainerTest.java \
zapsdtest/testframework/containers/base/TraversableContainerTest.java \
zapsdtest/testframework/containers/base/IterableContainerTest.java \
zapsdtest/testframework/containers/base/MutableIterableContainerTest.java \
zapsdtest/testframework/containers/base/MembershipContainerTest.java \
zapsdtest/testframework/containers/base/InsertableContainerTest.java \
zapsdtest/testframework/containers/base/RemovableContainerTest.java \
zapsdtest/testframework/containers/base/ReallocableContainerTest.java \
zapsdtest/testframework/containers/base/ResizableContainerTest.java \
zapsdtest/testframework/containers/sequences/SequenceTest.java \
zapsdtest/testframework/containers/sequences/MutableSequenceTest.java \
zapsdtest/testframework/containers/sequences/VectorTest.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/VectorITest.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/generic/XVectorITest.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/generic/XVectorTest.java

vectortest:
	$(JavaC) -Xlint:unchecked -cp .:$(JUnitL) $(VECTOR_SRC)

runvector: vectortest
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-class zapsdtest.simpletest.apsd.classes.containers.sequences.VectorITest

DYNVECTOR_SRC = \
apsd/classes/utilities/Box.java \
apsd/classes/utilities/MutableNatural.java \
apsd/classes/utilities/Natural.java \
apsd/interfaces/traits/Accumulator.java \
apsd/interfaces/traits/Clearable.java \
apsd/interfaces/traits/MutableReference.java \
apsd/interfaces/traits/Predicate.java \
apsd/interfaces/traits/Reallocable.java \
apsd/interfaces/traits/Reference.java \
apsd/interfaces/containers/iterators/Iterator.java \
apsd/interfaces/containers/iterators/MutableIterator.java \
apsd/interfaces/containers/iterators/ForwardIterator.java \
apsd/interfaces/containers/iterators/BackwardIterator.java \
apsd/interfaces/containers/iterators/MutableForwardIterator.java \
apsd/interfaces/containers/iterators/MutableBackwardIterator.java \
apsd/interfaces/containers/base/Container.java \
apsd/interfaces/containers/base/ClearableContainer.java \
apsd/interfaces/containers/base/TraversableContainer.java \
apsd/interfaces/containers/base/IterableContainer.java \
apsd/interfaces/containers/base/MutableIterableContainer.java \
apsd/interfaces/containers/base/MembershipContainer.java \
apsd/interfaces/containers/base/InsertableContainer.java \
apsd/interfaces/containers/base/RemovableContainer.java \
apsd/interfaces/containers/base/ReallocableContainer.java \
apsd/interfaces/containers/base/ResizableContainer.java \
apsd/interfaces/containers/sequences/Sequence.java \
apsd/interfaces/containers/sequences/MutableSequence.java \
apsd/interfaces/containers/sequences/Vector.java \
apsd/interfaces/containers/sequences/InsertableAtSequence.java \
apsd/interfaces/containers/sequences/RemovableAtSequence.java \
apsd/interfaces/containers/sequences/DynVector.java \
apsd/classes/containers/sequences/abstractbases/VectorBase.java \
apsd/classes/containers/sequences/abstractbases/LinearVectorBase.java \
apsd/classes/containers/sequences/abstractbases/DynLinearVectorBase.java \
apsd/classes/containers/sequences/DynVector.java \
zapsdtest/testframework/containers/ContainerBaseTest.java \
zapsdtest/testframework/containers/base/ContainerTest.java \
zapsdtest/testframework/containers/base/ClearableContainerTest.java \
zapsdtest/testframework/containers/base/TraversableContainerTest.java \
zapsdtest/testframework/containers/base/IterableContainerTest.java \
zapsdtest/testframework/containers/base/MutableIterableContainerTest.java \
zapsdtest/testframework/containers/base/MembershipContainerTest.java \
zapsdtest/testframework/containers/base/InsertableContainerTest.java \
zapsdtest/testframework/containers/base/RemovableContainerTest.java \
zapsdtest/testframework/containers/base/ReallocableContainerTest.java \
zapsdtest/testframework/containers/base/ResizableContainerTest.java \
zapsdtest/testframework/containers/sequences/SequenceTest.java \
zapsdtest/testframework/containers/sequences/MutableSequenceTest.java \
zapsdtest/testframework/containers/sequences/VectorTest.java \
zapsdtest/testframework/containers/sequences/InsertableAtSequenceTest.java \
zapsdtest/testframework/containers/sequences/RemovableAtSequenceTest.java \
zapsdtest/testframework/containers/sequences/DynVectorTest.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/DynVectorITest.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/generic/XDynVectorITest.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/generic/XDynVectorTest.java

dynvectortest:
	$(JavaC) -Xlint:unchecked -cp .:$(JUnitL) $(DYNVECTOR_SRC)

rundynvector: dynvectortest
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-class zapsdtest.simpletest.apsd.classes.containers.sequences.DynVectorITest

SEQ_SRC = \
apsd/classes/utilities/*.java \
apsd/interfaces/traits/*.java \
apsd/interfaces/containers/iterators/*.java \
apsd/interfaces/containers/base/*.java \
apsd/interfaces/containers/sequences/*.java \
apsd/classes/containers/sequences/abstractbases/*.java \
apsd/classes/containers/sequences/*.java \
zapsdtest/testframework/containers/ContainerBaseTest.java \
zapsdtest/testframework/containers/base/*.java \
zapsdtest/testframework/containers/sequences/*.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/*.java \
zapsdtest/simpletest/apsd/classes/containers/sequences/generic/*.java

seqtest:
	$(JavaC) -Xlint:unchecked -cp .:$(JUnitL) $(SEQ_SRC)

runseq: seqtest
	$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
	  --select-package zapsdtest.simpletest.apsd.classes.containers.sequences


LIST_SRC = \
apsd/classes/utilities/*.java \
apsd/interfaces/traits/*.java \
apsd/interfaces/containers/iterators/*.java \
apsd/interfaces/containers/base/*.java \
apsd/interfaces/containers/sequences/*.java \
apsd/classes/containers/sequences/abstractbases/*.java \
apsd/classes/containers/sequences/*.java \
apsd/interfaces/containers/collections/Collection.java \
apsd/interfaces/containers/collections/Chain.java \
apsd/interfaces/containers/collections/List.java \
apsd/classes/containers/collections/concretecollections/bases/LLNode.java \
apsd/classes/containers/collections/concretecollections/bases/LLChainBase.java \
apsd/classes/containers/collections/concretecollections/bases/VChainBase.java \
apsd/classes/containers/collections/concretecollections/LLList.java \
apsd/classes/containers/collections/concretecollections/VList.java \
zapsdtest/testframework/containers/ContainerBaseTest.java \
zapsdtest/testframework/containers/base/*.java \
zapsdtest/testframework/containers/sequences/*.java \
zapsdtest/testframework/containers/collections/CollectionTest.java \
zapsdtest/testframework/containers/collections/ChainTest.java \
zapsdtest/testframework/containers/collections/ListTest.java \
zapsdtest/simpletest/apsd/classes/containers/collections/concretecollections/generic/XListTest.java \
zapsdtest/simpletest/apsd/classes/containers/collections/concretecollections/generic/XListITest.java \
zapsdtest/simpletest/apsd/classes/containers/collections/concretecollections/LLListITest.java \
zapsdtest/simpletest/apsd/classes/containers/collections/concretecollections/VListITest.java

listtest:
		$(JavaC) -Xlint:unchecked -cp .:$(JUnitL) $(LIST_SRC)

runlist: listtest
		$(JavaVM) -jar $(JUnitC) execute --details tree --class-path . \
		 --select-class zapsdtest.simpletest.apsd.classes.containers.collections.concretecollections.LLListITest \
		 --select-class zapsdtest.simpletest.apsd.classes.containers.collections.concretecollections.VListITest
