package abc;

public class MencariBilGanjil1sd10 {
	public void ganjil()
	{
		//Deklarasi dan inisiasi
		int i = 1;
		//perulangan dengan while
		while (i < 11) {//Awal Blok while
			//kondisi
			if(i % 2 == 1) {  //Awal Blok if
				System.out.println(i);
			} //Akhir blok if
			//var i ditambah 1
			//pada setiap perulangan
			i++;
		} //Akhri blok while
	}

}
