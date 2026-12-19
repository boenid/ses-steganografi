/*Gömülü mesaj içeren ses dosyasından mesajı okur. (sims)*/

import java.io.RandomAccessFile;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.lang.StringBuilder;

public class cosm {
	public static void main(String args[]) {
		try {
			RandomAccessFile raf = new RandomAccessFile(args[0], "rw");

			byte[] chunkT = new byte[4];
						
			raf.seek(34);
			short ornekU = (short) (Short.reverseBytes(raf.readShort()) / 8);
/*KONTROL*/ System.out.println("Bir örnek uzunluğu (byte): " + ornekU);

			int chunkU = 2;
			
			while (raf.getFilePointer() < raf.length()) {
				raf.read(chunkT);
				String chunkID = new String (chunkT, StandardCharsets.US_ASCII);
				chunkU = Integer.reverseBytes(raf.readInt());
				
				if (chunkID.equals("data"))
					break;

				raf.skipBytes(chunkU);
			}

			StringBuilder gizliMetin = new StringBuilder();
			byte[] tampon = new byte[ornekU];

			int metinU = raf.readInt(), i = 0, atlanacakU;

			if (ornekU < Integer.BYTES)
				for (atlanacakU = ornekU; atlanacakU < Integer.BYTES; atlanacakU += ornekU);
			else
				atlanacakU = ornekU;

			atlanacakU -= Integer.BYTES;

/*KONTROL*/	System.out.println("gizlenen metin karakter uzunluğu bulundu: " + metinU + '\n' +
/*KONTROL*/						"bu noktadan atlanacak değer: " + atlanacakU);

			raf.skipBytes(atlanacakU + (atlanacakU % 2));
			
			while (i < metinU && raf.getFilePointer() < raf.length()) {
				raf.read(tampon);
				gizliMetin.append((char) tampon[0]);	
				++i;
			}

			System.out.println("Gizlenen metin: " + gizliMetin.toString());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
