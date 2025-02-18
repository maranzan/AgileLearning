package oop.utils;

import oop.streams.Stream.Listener;

public class ByteStreamTest {

	public static void main(String[] args) {
		int bufferCapacity = 10;
		int numBytes = 100;
		byte[] producedData = new byte[numBytes];
		byte[] consumedData = new byte[numBytes];

		ByteOutputStream os = new ByteOutputStream(bufferCapacity);
		ByteInputStream is = new ByteInputStream(os);
		BufferedByteOutputStream bos = new BufferedByteOutputStream(bufferCapacity, os);

		// Thread Producteur
		Thread producer = new Thread(() -> {
			for (int i = 0; i < numBytes; i++) {
				byte b = (byte) i;
				producedData[i] = b;
				bos.write(b);
				System.out.println("[Producteur] Écrit : " + b);
				try {
					Thread.sleep(10); // Pause pour simuler un producteur lent
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			os.close();
			System.out.println("[Producteur] Fin de production.");
		});

		// Thread Consommateur
		Thread consumer = new Thread(() -> {
			int index = 0;
			while (!is.closed() || is.available()) {
				if (is.available()) {
					consumedData[index] = is.read();
					System.out.println("[Consommateur] Lu : " + consumedData[index]);
					index++;
				}
			}
			System.out.println("[Consommateur] Fin de consommation.");
		});

		// Lancement des threads
		producer.start();
		consumer.start();

		// Attente de la fin des threads
		try {
			producer.join();
			consumer.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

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
}
