package abc;

public class BilFibonacci {
	public void fibonacci()
	{
//		Deklarasi dan Inisialisaasi
		int i = 0; // Angka pertama
		int j = 1; // Angka kedua
		while (i <= 10) {
		    System.out.println(i); // Cetak i saja agar akurat
		    
		    i = i + j; // i sekarang menjadi angka berikutnya (misal: 1+1 = 2)
		    j = i - j; // j sekarang menjadi angka i sebelumnya (2-1 = 1)
		}
	}
}