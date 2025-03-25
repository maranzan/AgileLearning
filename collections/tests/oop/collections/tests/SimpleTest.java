package oop.collections.tests;

import oop.collections.IList;
public class SimpleTest {
	
	boolean Show_Details = false;
	
	public SimpleTest(boolean Show_Details) {
		this.Show_Details = Show_Details;
	}
	
	public boolean run(IList list) {
		list.updateAt(5, "ouloulou");
		if(!list.elementAt(5).equals("ouloulou")) {
			return false;
		}
		list.insertAt(0, "giroud");
		if(!list.elementAt(0).equals("giroud")) {
			return false;
		}
        list.remove("ouloulou");
        if(list.contains("ouloulou")) {
			return false;
		}
		return true;
		
	}
	
}
