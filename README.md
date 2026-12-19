# Ses Steganografi

WAV dosyasına, dosya boyutunu değiştirmeden kısa metin gizleyen Java programları.

- `sims.java`: en çok 160 karakterlik metni ses dosyasına gömer. **Verilen dosyanın üzerine yazar**, kopyasıyla çalışın.
- `cosm.java`: gömülü metni okur.
- `wavcode.java`: WAV içinde `fmt ` bölümünün yerini bulan deneme.

`java sims.java ses.wav` ve `java cosm.java ses.wav`
