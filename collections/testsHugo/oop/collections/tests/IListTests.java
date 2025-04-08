package oop.collections.tests;

import factory.IList.IListFactory;
import oop.collections.IList;
import oop.utils.collections.ArrayList;

public class IListTests {
	
	private final IListFactory factory;
	
	public IListTests(IListFactory iListFactory) {
		factory = iListFactory;
		try {
			test01();
			test02();
			test03();
			test04();
			test05();
			test06();
			test07();
			test08();
			test09();
			
		} catch (Exception e) {
			System.out.println(this.toString() + " FAILED");
			System.out.println(e);
			throw e;
		}
		
		System.out.println(this.toString() + " PASSED");
	}
	
	public void print(String str) {
		System.out.println("Test IList : " + str);
	}

	/*
	 * contructeur classique
	 */
	public void test01() {
		print("Test 01 - Constructeur");
		IList list = factory.createEmptyIList();
		if (list.length() != 0) {
			throw new RuntimeException("List non vide");
		}
	}

	/*
	 * Constructeur avec tableau
	 */
	public void test08() {
		print("Test 08 - Constructeur tableau");
		Object[] array = { "X", "Y", "Z" };
		
		IList list = factory.createFromArray(array);


		if (list.length() != array.length) {
			throw new RuntimeException("Mauvaise taille");
		}

		for (int i = 0; i < array.length; i++) {
			if (!list.elementAt(i).equals(array[i])) {
				throw new RuntimeException("Inégalité dans le constructeur array");
			}
		}
	}
	/*
	 * constructeur depuis une autre liste
	 */

	public void test09() {
		print("Test 09 - Constructeur d'une liste");
		
		IList list = factory.createEmptyIList();

		list.insertAt(0, "C");
		list.insertAt(0, "B");
		list.insertAt(0, "A");

		IList copiedList = factory.createFromICollection(list);

		if (copiedList.length() != list.length()) {
			throw new RuntimeException("Erreur: taille inégale.");
		}

		for (int i = 0; i < list.length(); i++) {
			if (!copiedList.elementAt(i).equals(list.elementAt(i))) {
				throw new RuntimeException("Erreur: copie inégale.");
			}
		}
	}

	/*
	 * teste insertion
	 */
	public void test02() {
		print("Test 02 - Insertion d'éléments");
		IList list = factory.createEmptyIList();


		list.insertAt(0, "A");
		list.insertAt(1, "B");

		if (list.length() != 2) {
			throw new RuntimeException("Taille incorrect");
		}
	}

	// Test 3 : Vérification de l'accès aux éléments
	public void test03() {
		print("Test 03 - Accès aux éléments");
		IList list = factory.createEmptyIList();


		list.insertAt(0, "A");
		list.insertAt(1, "B");

		if (!list.elementAt(0).equals("A") || !list.elementAt(1).equals("B")) {
			throw new RuntimeException("Les éléments ne sont pas correctement récupérés.");
		}

		System.out.println("Test 03 réussi.");
	}

	// Test 4 : Vérification de l'insertion à un index invalide
	public void test04() {
		print("Test 04 - Insertion à un index invalide");
		IList list = factory.createEmptyIList();


		try {
			list.insertAt(-1, "A");
			throw new RuntimeException("Insertion peu etre trop efficase :D");
		} catch (IndexOutOfBoundsException e) {
		}
	}
	/*
	 * Suppression d'un élément
	 */

	public void test05() {
		print("Test 05 - Suppression d'élément");
		IList list = factory.createEmptyIList();


		list.insertAt(0, "A");
		list.insertAt(1, "B");
		Object removed = list.removeAt(0); // Suppression de l'élément à index 0

		if (!removed.equals("A") || list.length() != 1) {
			throw new RuntimeException("Toujours debout ! Toujours vivant ! Suppression marche pas");
		}

	}

	/*
	 * Methode contains()
	 */
	public void test06() {
		print("Test 06 - Vérification de la méthode contains");
		IList list = factory.createEmptyIList();


		list.insertAt(0, "A");
		list.insertAt(1, "B");

		if (!list.contains("A") || list.contains("C")) {
			throw new RuntimeException("Y'a A, mais pas C, a refaire");
		}

	}

	// Test 7 : Vérification de la méthode `toArray`
	public void test07() {
		print("Test 07 - Vérification de la méthode toArray");
		IList list = factory.createEmptyIList();


		list.insertAt(0, "A");
		list.insertAt(1, "B");

		Object[] array = new Object[2];
		list.toArray(array);

		if (!array[0].equals("A") || !array[1].equals("B")) {
			throw new RuntimeException("To array marche pô");
		}

	}
}
