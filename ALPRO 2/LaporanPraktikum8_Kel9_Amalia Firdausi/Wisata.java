package Praktikum8;
public class Wisata extends JawaTimur {
    private String wisata;
    private String lokasi;
    private String jenis;
    public Wisata(){
        this.wisata = "Wisata apa tu?";
        this.lokasi = "Tidak terindetifikasi";
        this.jenis = "Tidak teridentifikasi";
    }
    public Wisata (String wisata, String lokasi){
        this.wisata = wisata;
        this.lokasi = lokasi;
        this.jenis = "Tidak teridentifikasi";
    }
    public Wisata (String wisata, String lokasi, String jenis){
        this.wisata = wisata;
        this.lokasi = lokasi;
        this.jenis = jenis;
    }
    public void info(){
        System.out.println("Wisata : "+this.wisata);
        System.out.println("Lokasi : "+this.lokasi);
        System.out.println("Jenis wisata : "+this.jenis+"\n");
    }
}
