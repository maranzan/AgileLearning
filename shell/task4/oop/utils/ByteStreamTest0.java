package oop.utils;

import oop.streams.Stream.Listener;

public class ByteStreamTest0 {
	static int bufferCapacity = 2;
	static int numBytes = 100;
	static byte[] producedData = new byte[numBytes];
	static byte[] consumedData = new byte[numBytes];

	static ByteOutputStream os = new ByteOutputStream(bufferCapacity);
	static ByteInputStream is = new ByteInputStream(os);
	
	static StreamListener los = new StreamListener();

	public static void main(String[] args) {
		os.set(los);
		
		
		// Vérification des données
		boolean success = true;
		for (int i = 0; i < numBytes; i++) {
			if (producedData[i] != consumedData[i]) {
				success = false;
				System.out.println("Erreur : produit " + producedData[i] + " != consommé " + consumedData[i]);
			}
		}

		if (success) {
			System.out.println("Test réussi : tous les bytes ont été transmis correctement !");
		} else {
			System.out.println("Test échoué : des données ont été perdues ou altérées.");
		}
	}
	
	static int indexOs = 0;
	public void write() {
		os.write(producedData[indexOs]);
		indexOs++;
	}
	
	static int indexIs = 0;
	public void read() {
		os.write(producedData[indexIs]);
		indexIs++;
	}
}
