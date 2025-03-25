package oop.collections.tests;

import oop.collections.ICollection.Iterator;
import oop.collections.IList;
public class Test {
	
	boolean Show_Details = false;
	
	public Test(boolean Show_Details) {
		this.Show_Details = Show_Details;
	}
	
	public boolean run(IList list) {
		System.out.println("\nTest : "+list.getClass().getSimpleName()+"\n");
		IList a = list;
		for(int i = 0; i<200; i++) {
			a.insertAt(i, i);
			if(a.length() < i) {
				System.out.println("! Failure : insertAt unsuccessful");
				return false;
			}
		}
		System.out.println("insertAt 	successful");
		
		if(Show_Details) {
			System.out.print("contains :");
		}
		for(int i = 0; i<200; i++) {
			if(Show_Details) {
				System.out.print(i+" at ");
			}
			if(!a.contains(i)) {
				System.out.println("! Failure : contains unsuccessful");
				return false;
			}
			if((int)a.elementAt(i) != i) {
				System.out.println("! Failure : elementAt unsuccessful");
				return false;
			}
			if(Show_Details) {
				System.out.print(i+", ");
			}
		}
		if(Show_Details) {
			System.out.print("\n");
		}
		System.out.println("contains 	successful");
		System.out.println("elementAt 	successful");
		
		Object[] o = new Object[200];
		
		for(int i = 0; i<200; i++) {
			o[i] = a.removeAt(0);
			try {
				if(a.elementAt(199-i)!=null) {
					System.out.println("! Failure : removeAt unsuccessful");
					return false;
				}
			} catch (IndexOutOfBoundsException e) {
				if(Show_Details) {
					System.out.println("Removing "+i);
				}
			}
		}
		if(Show_Details) {
			System.out.print("Objects removed : ");
			for(int i = 0; i<200; i++) {
				System.out.print(o[i]+", ");
			}
			System.out.print("\nTab size after remove : "+a.length()+"\n");
		}
		for(int i = 0; i<200; i++) {
			if(!(o[i].equals(i))) {
				System.out.println("! Failure : removeAt unsuccessful");
				return false;
			}
		}
		System.out.println("removeAt 	successful");
		
		
		// Test iterator
        a = list;
        for (int i = 0; i < 200; i++) {
            a.insertAt(i, i);
        }

        Iterator iterator = a.iterator();
        int index = 0;
        while (iterator.hasNext()) {
            if (!iterator.next().equals(index)) {
                System.out.println("! Failure : iterator unsuccessful");
                return false;
            }
            index++;
        }
        System.out.println("iterator   	successful");
        
        for(int i = 0; i < 200; i++) {
        	a.updateAt(199-i, i);
        }
        
        if(Show_Details) {
        	Iterator i = a.iterator();
			System.out.print("After update : ");
			while(i.hasNext()) {
				System.out.print(i.next()+", ");
			}
			System.out.print("\n");
		}
        
        index = 199;
        while (iterator.hasNext()) {
            if (!iterator.next().equals(index)) {
                System.out.println("! Failure : updateAt unsuccessful");
                return false;
            }
            index--;
        }
        System.out.println("updateAt 	successful");
        
        while(a.contains(12)) {
        	a.remove(12);
        }
        index = 0;
        while (iterator.hasNext()) {
            if (iterator.next().equals(12)) {
                System.out.println("! Failure : remove unsuccessful");
                return false;
            }
            index++;
        }
        System.out.println("remove	successful");
		
        
        for(int i = 0; i < 199; i++) {
        	a.updateAt(i, i);
        }
        
        Object[] array = new Object[200];
        a.toArray(array);

        for (int i = 0; i < 199; i++) {
            if (!array[i].equals(i)) {
                System.out.println("! Failure : toArray unsuccessful");
                return false;
            }
        }
        System.out.println("toArray 	successful");
        
        try {
        	System.out.println("\nInvalid insertAt :");
        	a.insertAt(300, "john");
        } catch (IndexOutOfBoundsException e) {
        	System.out.println("	Successfully failed");
        }
        try {
        	System.out.println("Invalid elementAt :");
        	a.elementAt(300);
        } catch (IndexOutOfBoundsException e) {
        	System.out.println("	Successfully failed");
        }
        try {
        	System.out.println("Invalid removeAt :");
        	a.removeAt(300);
        } catch (IndexOutOfBoundsException e) {
        	System.out.println("	Successfully failed");
        }
        
        
		return true;
		
	}
	
}
