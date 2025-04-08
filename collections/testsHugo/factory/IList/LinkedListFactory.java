package factory.IList;

import oop.collections.ICollection;
import oop.collections.IList;
import oop.utils.collections.ArrayList;
import oop.utils.collections.LinkedList;

public class LinkedListFactory implements IListFactory{

	@Override
	public IList createEmptyIList() {
		return new LinkedList();
	}

	@Override
	public IList createFromArray(Object[] objetcs) {
		return new LinkedList(objetcs);
	}

	@Override
	public IList createFromICollection(ICollection c) {
		return new LinkedList(c);
	}

}
