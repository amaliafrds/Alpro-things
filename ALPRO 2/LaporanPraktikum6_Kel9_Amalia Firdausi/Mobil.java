package Mobil;
public class Mobil {
    String Merk, Warna, Jenis;
    int Silinder, Unit; 
    public void InfoMobil(int noMobil){
        System.out.println("mobil" + noMobil + " = " + Merk + " "+ Warna + " " + Jenis + " " + Silinder + " " + Unit);
    }
}