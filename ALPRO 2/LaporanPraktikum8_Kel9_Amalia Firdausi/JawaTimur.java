package Praktikum8;
public class JawaTimur {
    private String kota;
    private String waliKota;
    public JawaTimur(){
        this.kota = "Kota apa?";
        this.waliKota = "Tidak teridentifikasi";
    }
    public JawaTimur(String K, String W){
        this.kota = K;
        this.waliKota = W;
    }
    public void info(){
        System.out.println("Kab/Kota : " + this.kota);
        System.out.println("Bupati/Walikota : "+this.waliKota+"\n");
    }
}
