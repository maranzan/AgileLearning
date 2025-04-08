package factory.IList;

import oop.collections.ICollection;
import oop.collections.IList;

public interface IListFactory {
	IList createEmptyIList();
	IList createFromArray(Object[] objetcs);
	IList createFromICollection(ICollection c);
}
