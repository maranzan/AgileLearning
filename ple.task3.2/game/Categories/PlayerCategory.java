package Categories;

import engine.model.Category;

public class PlayerCategory extends Category{

	@Override
	public boolean equals(Category c) {
		return true;
	}

	@Override
	public boolean specializes(Category c) {
		// TODO Auto-generated method stub
		return false;
	}
	
}
