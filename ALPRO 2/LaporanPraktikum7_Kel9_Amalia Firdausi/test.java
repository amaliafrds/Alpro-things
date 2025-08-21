package Praktikum7;
public class test {
    public static void main(String[] args) {
        Kendaraan k = new Kendaraan();
        kendaraanDarat kd = new kendaraanDarat("Mobil","stick shift");
        kendaraanLaut kl = new kendaraanLaut("Kapal", "Battleship");
        sepedaMotor sm = new sepedaMotor("Beat", "Matic", 2020, "AG 8976 OP");
        perahuLayar pl = new perahuLayar ("Sekoci Bermuda");
        k.infoKendaraan();
        kd.info();
        kl.info();
        sm.info();
        pl.info();
    }  
}
