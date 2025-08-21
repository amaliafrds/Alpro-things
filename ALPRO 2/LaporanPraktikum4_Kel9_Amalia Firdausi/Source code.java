import java.util.Arrays;
import java.util.Scanner;
public class Tugas4 {
    static Scanner scanner = new Scanner (System.in);
    public static void main(String[] args) {
    int [] data = {1, 2, 3, 4};
    System.out.println("Original array : " + Arrays.toString(data));
    System.out.println();
    cekIndex(data);
    }  
    public static void cekIndex (int [] a){
    System.out.println("Masukkan posisi indeks yang akan disisipkan angka");
    int ind = scanner.nextInt();
    System.out.println("Masukkan angka yang akan disisipkan dalam indeks");
    int num = scanner.nextInt();
    System.out.println();
    System.out.println("Penyisipan dalam rentang");
        try{
            if (ind < 0 || ind >= a.length) {
                throw new ArrayIndexOutOfBoundsException();
            }
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("input indeks tidak sesuai");
            System.out.println("Posisi indeks harus berada pada " + Arrays.toString(a));
            return;
        }
    int []b = arrayOk(a, ind, num);

    System.out.println("New Array : " + Arrays.toString(b));
    System.out.println();
    System.out.println("Penyisipan angka di indeks " + ind);
    System.out.println("Tedapat angka " + num + " yang telah disisipkan di dalam array baru");    
    } 
    public static int[]arrayOk (int [] arr, int x, int y){
    int p = arr.length;
    int [] newArr = new int [p + 1];
        for(int i = 0; i<p+1; i++){
            if (i < x){
                newArr[i] = arr[i];
            }else if (i == x){
                newArr[i] = y;
            }else{
                newArr[i] = arr[i-1];
            }   
        }
        return newArr;
    }
}
