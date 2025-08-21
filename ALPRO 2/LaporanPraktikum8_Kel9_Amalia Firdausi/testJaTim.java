package Praktikum8;
public class testJaTim {
    public static void main(String[] args) {
        JawaTimur jT1 = new JawaTimur();
        JawaTimur jT2 = new JawaTimur("Surabaya", "Eri Cahyadi");
        makananKhas mK1 = new makananKhas();
        makananKhas mK2 = new makananKhas("Rujak Cingur", "Surabaya");
        Wisata w1 = new Wisata ();
        Wisata w2 = new Wisata ("Songa Adventure", "Probolinggo");
        Wisata w3 = new Wisata ("Madakaripura", "Probolinggo", "Alam");
        jT1.info();
        jT2.info();
        mK1.info();
        mK2.info();
        w1.info();
        w2.info();
        w3.info();      
    }    
}
