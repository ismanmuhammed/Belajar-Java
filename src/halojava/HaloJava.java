package halojava;
import abc.*;

public class HaloJava {
    public static void main(String[] args) {
//    	DEKLARASI DAN INISIALISASI
    	int bilangan = 1;
//    	SWITCH CASE
    	switch (bilangan)
    	{
    	case 1:
    		System.out.println("Berikut adalah bilangan fibonacci 1-10");
    		BilFibonacci baru = new BilFibonacci();
    		baru.fibonacci();
    		break;
    	case 2:
    		System.out.println("Berikut adalah bilangan ganjil 1-10");
    		MencariBilGanjil1sd10 baru1 = new MencariBilGanjil1sd10();
    		baru1.ganjil();
    		break;
    	case 3:
    		System.out.println("Berikut adalah bilangan genap 1-10");
    		MencariBilGenap1sd10 baru2 = new MencariBilGenap1sd10();
    		baru2.genap();
    		break;
    	default:
    		System.out.print("Masukkan kode yang benar");    		
    	}
    }
}
/**
ini adalah komentar
tapi multiline

*/
