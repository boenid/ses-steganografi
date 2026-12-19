/*Girilen metni ses dosyasına ses dosyasının boyutunu değiştirmeden gömer.*/

import java.io.RandomAccessFile;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class sims {
	public static void main(String[] args) {
		Scanner giris = new Scanner (System.in);
		System.out.println("Hoş geldiniz!\n" +
							"Ses dosyasına gömmek üzre bir metin giriniz: ");

		int metinB;
		boolean girisK;
		girisK = false;

		String gomulecekMetin;

		do {
			gomulecekMetin = giris.nextLine();

			if ((metinB = gomulecekMetin.length()) > 160) {
				System.out.println("Girilen metin 160 karakteri aşamaz, n'ayır n'olamaz!\n");
				girisK = true;
			}
			else
				girisK = false;

/*KONTROL*/System.out.println("Gönülecek metnin uzunluğu: " + metinB);				
		} while (girisK);
		

		try (RandomAccessFile raf = new RandomAccessFile(args[0], "rw")) {			
			byte[] chunkT = new byte[4];
			
			raf.seek(34);
			short ornekU = (short) (Short.reverseBytes(raf.readShort()) / 8);

			int chunkU = 2;

			while (raf.getFilePointer() < raf.length()) {
				raf.read(chunkT);
				String chunkID = new String (chunkT, StandardCharsets.US_ASCII);
				chunkU = Integer.reverseBytes(raf.readInt());
				
				if (chunkID.equals("data"))
					break;

				raf.skipBytes(chunkU);
			}

			int i = 0, atlanacakU;

			if (ornekU < Integer.BYTES)
				for (atlanacakU = ornekU; atlanacakU < Integer.BYTES; atlanacakU += ornekU);
			else
				atlanacakU = ornekU;

			byte[] tampon = new byte[ornekU];

			raf.writeInt(metinB);

/*KONTROL*/	raf.seek(raf.getFilePointer() - Integer.BYTES);
/*KONTROL*/	System.out.println("Yazılan sayı: " + raf.readInt());	

			atlanacakU -= Integer.BYTES; //write işlemi pointerı kaydırmıştı. Başa çektik.
			
			raf.skipBytes(atlanacakU + (atlanacakU % 2));
			
			while (raf.getFilePointer() < raf.length() && i < gomulecekMetin.length()) {
				raf.read(tampon);
				tampon[0] = (byte) gomulecekMetin.charAt(i++);
				raf.seek(raf.getFilePointer() - ornekU);
				raf.write(tampon);
			}

			System.out.println("Girilen metin, ses dosyasına gömüldü.");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
