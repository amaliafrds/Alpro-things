package Praktikum8;
public class makananKhas extends JawaTimur {
    private String kota;
    private String makanan;
    public makananKhas(){
        this.makanan = "Makanan apa?";
        this.kota = "Tidak teridentifikasi";
    }
    public makananKhas(String m, String k){
        this.makanan = m;
        this.kota = k;
    }
    public void info(){      
        System.out.println("Makanan : " + this.makanan);
        System.out.println("Asal : " + this.kota+"\n");
    }   
}
