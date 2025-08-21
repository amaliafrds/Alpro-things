import java.util.Scanner;
public class Tugas3 {   
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Masukkan 8 angka random : ");
        int[] bil = new int [8];
        for (int i = 0; i<bil.length; i++){
            bil [i] = scanner.nextInt();
        }
        System.out.println("Data sebelum : ");
        tampil(bil);
        selectionSort(bil);
        System.out.println("Data sesudah : ");
        tampil(bil);
    }
    public static void tampil(int [] q){
        for (int i=0; i<q.length; i++){
            System.out.print(q[i]+" ");
        }
        System.out.println();
    }
    public static void selectionSort(int[] p){
        for (int i = 0; i<p.length-1; i++){
            int max = i;
            for (int j = i+1; j<p.length; j++){
                if(p[j]>p[max]){
                    max=j;
                }
            }
            if(max != i){
                int save = p[max];
                p[max]=p[i];
                p[i]=save;
            }
        }
    }
}
