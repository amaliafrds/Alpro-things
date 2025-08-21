package Mobil;
public class tesMobil {
    public static void main(String[] args) {
        Mobil Mobil1 = new Mobil();
        Mobil1.Merk = "Toyota";
        Mobil1.Warna = "Biru";
        Mobil1.Jenis = "Minibus";
        Mobil1.Silinder = 2000;
        Mobil1.Unit = 7;
        Mobil1.InfoMobil(1);
        
        Mobil Mobil2 = new Mobil();
        Mobil2.Merk = "Daihatsu";
        Mobil2.Warna = "Hitam";
        Mobil2.Jenis = "Pick Up";
        Mobil2.Silinder = 1500;
        Mobil2.Unit = 2;
        Mobil2.InfoMobil(2);
        
        Mobil Mobil3 = new Mobil();
        Mobil3.Merk = "Suzuki";
        Mobil3.Warna = "Silver";
        Mobil3.Jenis = "SUV";
        Mobil3.Silinder = 1800;
        Mobil3.Unit = 5;
        Mobil3.InfoMobil(3);
        
        Mobil Mobil4 = new Mobil();
        Mobil4.Merk = "Honda";
        Mobil4.Warna = "Merah";
        Mobil4.Jenis = "Sedan";
        Mobil4.Silinder = 1300;
        Mobil4.Unit = 5;
        Mobil4.InfoMobil(4);
    }  
}
