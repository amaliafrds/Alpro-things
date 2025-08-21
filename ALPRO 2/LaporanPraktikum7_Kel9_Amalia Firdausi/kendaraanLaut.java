package Praktikum7;
public class kendaraanLaut extends Kendaraan{
    private String nama, jenis;
    public kendaraanLaut(){
        this.nama = "belum teridentifikasi";
        this.jenis = "belum teridentifikasi";
    }
    public kendaraanLaut(String nama){
        this.nama = nama;
        this.jenis = "belum teridentifikasi";
    }
    public kendaraanLaut(String nama, String jenis){
        this.nama = nama;
        this.jenis = jenis;
    }
    public void info(){
        System.out.println("Ini kelas Kendaraan laut");
        System.out.println("Salah satu contohnya adalah " + this.nama);
        System.out.println("Jenis : " + this.jenis);
    }
    
}
