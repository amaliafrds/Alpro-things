package Praktikum7;
public class sepedaMotor extends kendaraanDarat {
    private String nama;
    private String jenis;
    private int tahun;
    private String plat;
    public sepedaMotor(String nama){
        this.nama = nama;
        this.jenis = "tak teridentifikasi";
        this.tahun = 0;
        this.plat = "tak teridentifikasi";
    }
    public sepedaMotor(String nama,String jenis, int tahun, String plat){
        this.nama = nama;
        this.jenis = jenis;
        this.tahun= tahun;
        this.plat = plat;
    }
    public void info(){
        System.out.println("Ini kelas Sepeda Motor");
        System.out.println("Jenis sepeda motor : " + this.jenis);
        System.out.println("Tahun sepeda motor : "+this.tahun);
        System.out.println("Plat : "+this.plat);
    }
}
