package Praktikum7;
public class kendaraanDarat extends Kendaraan {
    private String nama, jenis;
    public kendaraanDarat (){
        this.nama = "tak teridentifikasi";
        this.jenis = "tak teridentifikasi";
    }
    public kendaraanDarat(String nama){
        this.nama = nama;   
        this.jenis = "tak teridentifikasi";
    }
    public kendaraanDarat(String nama, String jenis) {
        this.jenis = jenis;
        this.nama = nama;
    }
    public void info(){
        System.out.println("Ini kelas Kendaraan Darat");
        System.out.println("Salah satu contohnya adalah " + this.nama);
        System.out.println("Jenis : " + this.jenis);    
    }
}
