import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class wavcode {
	public static void main(String[] args) {
		String kaynak_d = "istiklal_korosu-benzemez_kimse_sana.wav",
			   aranan_c = "fmt ";
		
	    int[] aranan_c_bytes = new int[aranan_c.length()];

		for (int i = 0; i < aranan_c.length(); ++i)
			aranan_c_bytes[i] = (int) aranan_c.charAt(i);

		try (FileInputStream fis = new FileInputStream(kaynak_d)) {
			int byte_degeri, eslesen_harf;
			boolean chunk_b = false;
			eslesen_harf = 0;

			for (int i = 0; (byte_degeri = fis.read()) != -1 && !chunk_b; ++i) {
				if (byte_degeri == aranan_c_bytes[eslesen_harf]) {
					eslesen_harf++;
					
					if (eslesen_harf == aranan_c.length())
						chunk_b = true;
				}
				else{
					chunk_b = false;
					eslesen_harf = 0;
				}
			}

			long chunk_bas = fis.getChannel().position() - aranan_c.length();

			System.out.println(aranan_c + " chunk şu byteta yer alıyor: " + chunk_bas);

			
		} catch (IOException e) {
			System.err.println("İşlem sırasında hata oluştu: " + e.getMessage());
		}
	}
}
