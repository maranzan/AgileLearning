package factory.IList;

import oop.collections.ICollection;
import oop.collections.IList;
import oop.utils.collections.ArrayList;

public class ArrayListFactory implements IListFactory{

	@Override
	public IList createEmptyIList() {
		return new ArrayList();
	}

	@Override
	public IList createFromArray(Object[] objetcs) {
		return new ArrayList(objetcs);
	}

	@Override
	public IList createFromICollection(ICollection c) {
		return new ArrayList(c);
	}

}
