package Praktikum7;
public class perahuLayar extends kendaraanLaut {
    private String jenis;
    public perahuLayar(){
        this.jenis = "belum teridentifikasi";
    }
    public perahuLayar(String jenis){
        this.jenis=jenis;
    }
    public void info(){
        System.out.println("Ini kelas Perahu Layar");
        System.out.println("Jenis perahu layar :" + this.jenis);
    }
}
