package oop.utils;


public class ByteStreamTest0 {
	static int bufferCapacity = 10;
	static int numBytes = 100;
	static int delay1 = 10;
	static int delay2 = 20;
	
	static byte[] consumedData = new byte[numBytes];

	static ByteOutputStream os = new ByteOutputStream(bufferCapacity);
	static ByteInputStream is = new ByteInputStream(os);
	
	static Consumer cons = new Consumer(is, numBytes, 10);
	static Producer prod = new Producer(os, numBytes, 10);
	
	
	public static void main(String[] args) {
		// Vérification des données
		prod.write();
		cons.read();
		while(!(cons.finished() && prod.finished())){
			
		}
		boolean success = true;
		for (int i = 0; i < numBytes; i++) {
			if (prod.producedData[i] != cons.consumedData[i]) {
				success = false;
				System.out.println("Erreur : produit " + cons.consumedData[i] + " != consommé " + consumedData[i]);
			}
		}

		if (success) {
			System.out.println("Test réussi : tous les bytes ont été transmis correctement !");
		} else {
			System.out.println("Test échoué : des données ont été perdues ou altérées.");
		}
	}
	
}
